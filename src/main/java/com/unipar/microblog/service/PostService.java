package com.unipar.microblog.service;

import com.unipar.microblog.entity.Post;
import com.unipar.microblog.entity.Usuario;
import com.unipar.microblog.repository.PostRepository;
import com.unipar.microblog.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Serviço para gerenciar operações relacionadas a posts
 * Projeto Unipar - Jefferson
 * 
 * Esta classe contém a lógica de negócio para operações com posts
 * e valida as regras de negócio antes de persistir no banco
 */
@Service
@Transactional
public class PostService {
    
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    /**
     * Cria um novo post
     * Valida se o autor existe antes de criar o post
     * @param post o post a ser criado
     * @return o post criado
     * @throws IllegalArgumentException se o autor não existe
     */
    public Post criarPost(Post post) {
        // Valida se o autor existe
        if (post.getAutor() == null || post.getAutor().getId() == null) {
            throw new IllegalArgumentException("Autor é obrigatório para criar um post");
        }
        
        Usuario autor = usuarioRepository.findById(post.getAutor().getId())
                .orElseThrow(() -> new IllegalArgumentException("Autor com ID " + post.getAutor().getId() + " não encontrado"));
        
        // Define o autor do post
        post.setAutor(autor);
        
        // Salva o post no banco
        return postRepository.save(post);
    }
    
    /**
     * Busca um post pelo ID
     * @param id ID do post
     * @return Optional contendo o post se encontrado
     */
    @Transactional(readOnly = true)
    public Optional<Post> buscarPostPorId(Long id) {
        return postRepository.findById(id);
    }
    
    /**
     * Lista posts em ordem cronológica (mais recentes primeiro)
     * @param page número da página (começando em 0)
     * @param size tamanho da página
     * @return página de posts ordenados cronologicamente
     */
    @Transactional(readOnly = true)
    public Page<Post> listarPostsCronologicos(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return postRepository.findAllOrderByCreatedAtDesc(pageable);
    }
    
    /**
     * Lista posts por relevância (mais curtidos primeiro)
     * @param page número da página (começando em 0)
     * @param size tamanho da página
     * @return página de posts ordenados por relevância
     */
    @Transactional(readOnly = true)
    public Page<Post> listarPostsPorRelevancia(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return postRepository.findAllOrderByLikesCountDesc(pageable);
    }
    
    /**
     * Lista posts de um autor específico
     * @param autorId ID do autor
     * @param page número da página (começando em 0)
     * @param size tamanho da página
     * @return página de posts do autor
     */
    @Transactional(readOnly = true)
    public Page<Post> listarPostsPorAutor(Long autorId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return postRepository.findByAutorIdOrderByCreatedAtDesc(autorId, pageable);
    }
    
    /**
     * Busca posts que contêm uma palavra específica
     * @param conteudo palavra a ser buscada
     * @param page número da página (começando em 0)
     * @param size tamanho da página
     * @return página de posts que contêm a palavra
     */
    @Transactional(readOnly = true)
    public Page<Post> buscarPostsPorConteudo(String conteudo, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return postRepository.findByConteudoContainingIgnoreCase(conteudo, pageable);
    }
    
    /**
     * Lista todos os posts sem paginação (para operações internas)
     * @return lista de todos os posts ordenados por data
     */
    @Transactional(readOnly = true)
    public List<Post> listarTodosPosts() {
        return postRepository.findAllOrderByCreatedAtDesc();
    }
    
    /**
     * Busca o post mais curtido
     * @return Optional contendo o post com mais curtidas
     */
    @Transactional(readOnly = true)
    public Optional<Post> buscarPostMaisCurtido() {
        return postRepository.findTopByOrderByLikesCountDesc();
    }
    
    /**
     * Busca posts populares (com mais de X curtidas)
     * @param minLikes número mínimo de curtidas
     * @param page número da página (começando em 0)
     * @param size tamanho da página
     * @return página de posts populares
     */
    @Transactional(readOnly = true)
    public Page<Post> buscarPostsPopulares(Long minLikes, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return postRepository.findPostsWithMinLikes(minLikes, pageable);
    }
    
    /**
     * Conta quantos posts um autor possui
     * @param autorId ID do autor
     * @return número de posts do autor
     */
    @Transactional(readOnly = true)
    public Long contarPostsPorAutor(Long autorId) {
        return postRepository.countByAutorId(autorId);
    }
    
    /**
     * Verifica se um post existe
     * @param id ID do post
     * @return true se o post existe, false caso contrário
     */
    @Transactional(readOnly = true)
    public boolean postExiste(Long id) {
        return postRepository.existsById(id);
    }
    
    /**
     * Atualiza o contador de curtidas de um post
     * @param postId ID do post
     * @param incrementar true para incrementar, false para decrementar
     * @return o post atualizado
     * @throws IllegalArgumentException se o post não existe
     */
    public Post atualizarContadorCurtidas(Long postId, boolean incrementar) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("Post com ID " + postId + " não encontrado"));
        
        if (incrementar) {
            post.incrementarLikes();
        } else {
            post.decrementarLikes();
        }
        
        return postRepository.save(post);
    }
}

