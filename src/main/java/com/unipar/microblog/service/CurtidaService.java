package com.unipar.microblog.service;

import com.unipar.microblog.entity.Curtida;
import com.unipar.microblog.entity.Post;
import com.unipar.microblog.entity.Usuario;
import com.unipar.microblog.repository.CurtidaRepository;
import com.unipar.microblog.repository.PostRepository;
import com.unipar.microblog.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Serviço para gerenciar operações relacionadas a curtidas
 * Projeto Unipar - Jefferson
 * 
 * Esta classe contém a lógica de negócio para operações com curtidas
 * e valida as regras de negócio antes de persistir no banco
 */
@Service
@Transactional
public class CurtidaService {
    
    @Autowired
    private CurtidaRepository curtidaRepository;
    
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PostService postService;
    
    /**
     * Adiciona uma curtida a um post
     * Regra de negócio: um usuário só pode curtir um post uma vez
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @return a curtida criada
     * @throws IllegalArgumentException se o post ou usuário não existem, ou se já foi curtido
     */
    public Curtida curtirPost(Long postId, Long usuarioId) {
        // Valida se o post existe
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("Post com ID " + postId + " não encontrado"));
        
        // Valida se o usuário existe
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário com ID " + usuarioId + " não encontrado"));
        
        // Valida se o usuário já curtiu o post
        if (curtidaRepository.existsByPostIdAndUsuarioId(postId, usuarioId)) {
            throw new IllegalArgumentException("Usuário já curtiu este post");
        }
        
        // Cria a nova curtida
        Curtida curtida = new Curtida(post, usuario);
        Curtida curtidaSalva = curtidaRepository.save(curtida);
        
        // Atualiza o contador de curtidas do post
        postService.atualizarContadorCurtidas(postId, true);
        
        return curtidaSalva;
    }
    
    /**
     * Remove uma curtida de um post
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @throws IllegalArgumentException se o post, usuário ou curtida não existem
     */
    public void removerCurtida(Long postId, Long usuarioId) {
        // Valida se o post existe
        if (!postRepository.existsById(postId)) {
            throw new IllegalArgumentException("Post com ID " + postId + " não encontrado");
        }
        
        // Valida se o usuário existe
        if (!usuarioRepository.existsById(usuarioId)) {
            throw new IllegalArgumentException("Usuário com ID " + usuarioId + " não encontrado");
        }
        
        // Busca a curtida específica
        Optional<Curtida> curtidaOpt = curtidaRepository.findByPostIdAndUsuarioId(postId, usuarioId);
        
        if (curtidaOpt.isEmpty()) {
            throw new IllegalArgumentException("Usuário não curtiu este post");
        }
        
        // Remove a curtida
        curtidaRepository.delete(curtidaOpt.get());
        
        // Atualiza o contador de curtidas do post
        postService.atualizarContadorCurtidas(postId, false);
    }
    
    /**
     * Verifica se um usuário curtiu um post
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @return true se o usuário curtiu o post, false caso contrário
     */
    @Transactional(readOnly = true)
    public boolean usuarioCurtiuPost(Long postId, Long usuarioId) {
        return curtidaRepository.existsByPostIdAndUsuarioId(postId, usuarioId);
    }
    
    /**
     * Busca a curtida específica de um usuário em um post
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @return Optional contendo a curtida se encontrada
     */
    @Transactional(readOnly = true)
    public Optional<Curtida> buscarCurtidaPorPostEUsuario(Long postId, Long usuarioId) {
        return curtidaRepository.findByPostIdAndUsuarioId(postId, usuarioId);
    }
    
    /**
     * Conta quantas curtidas um post possui
     * @param postId ID do post
     * @return número de curtidas do post
     */
    @Transactional(readOnly = true)
    public Long contarCurtidasDoPost(Long postId) {
        return curtidaRepository.countByPostId(postId);
    }
    
    /**
     * Conta quantas curtidas um usuário deu
     * @param usuarioId ID do usuário
     * @return número de curtidas do usuário
     */
    @Transactional(readOnly = true)
    public Long contarCurtidasDoUsuario(Long usuarioId) {
        return curtidaRepository.countByUsuarioId(usuarioId);
    }
    
    /**
     * Lista todas as curtidas de um post
     * @param postId ID do post
     * @return lista de curtidas do post
     */
    @Transactional(readOnly = true)
    public List<Curtida> listarCurtidasDoPost(Long postId) {
        return curtidaRepository.findByPostId(postId);
    }
    
    /**
     * Lista todas as curtidas de um usuário
     * @param usuarioId ID do usuário
     * @return lista de curtidas do usuário
     */
    @Transactional(readOnly = true)
    public List<Curtida> listarCurtidasDoUsuario(Long usuarioId) {
        return curtidaRepository.findByUsuarioId(usuarioId);
    }
    
    /**
     * Lista curtidas recentes (últimas 24 horas)
     * @return lista de curtidas recentes
     */
    @Transactional(readOnly = true)
    public List<Curtida> listarCurtidasRecentes() {
        // Calcula a data limite (24 horas atrás)
        java.time.LocalDateTime dataLimite = java.time.LocalDateTime.now().minusHours(24);
        return curtidaRepository.findRecentCurtidas(dataLimite);
    }
    
    /**
     * Lista os posts mais curtidos por um usuário
     * @param usuarioId ID do usuário
     * @return lista de IDs dos posts mais curtidos pelo usuário
     */
    @Transactional(readOnly = true)
    public List<Long> listarPostsMaisCurtidosPorUsuario(Long usuarioId) {
        return curtidaRepository.findMostLikedPostsByUsuario(usuarioId);
    }
    
    /**
     * Alterna o estado de curtida de um post
     * Se o usuário já curtiu, remove a curtida; se não curtiu, adiciona
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @return true se a curtida foi adicionada, false se foi removida
     */
    public boolean alternarCurtida(Long postId, Long usuarioId) {
        boolean jaCurtiu = usuarioCurtiuPost(postId, usuarioId);
        
        if (jaCurtiu) {
            removerCurtida(postId, usuarioId);
            return false; // Curtida removida
        } else {
            curtirPost(postId, usuarioId);
            return true; // Curtida adicionada
        }
    }
}
