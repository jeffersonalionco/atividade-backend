package com.unipar.microblog.service;

import com.unipar.microblog.entity.Usuario;
import com.unipar.microblog.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Serviço para gerenciar operações relacionadas a usuários
 * Projeto Unipar - Jefferson
 * 
 * Esta classe contém a lógica de negócio para operações com usuários
 * e valida as regras de negócio antes de persistir no banco
 */
@Service
@Transactional
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    /**
     * Cria um novo usuário
     * Valida se o username já existe antes de criar
     * @param usuario o usuário a ser criado
     * @return o usuário criado
     * @throws IllegalArgumentException se o username já existe
     */
    public Usuario criarUsuario(Usuario usuario) {
        // Valida se o username já existe
        if (usuarioRepository.existsByUsername(usuario.getUsername())) {
            throw new IllegalArgumentException("Username '" + usuario.getUsername() + "' já está em uso");
        }
        
        // Salva o usuário no banco
        return usuarioRepository.save(usuario);
    }
    
    /**
     * Atualiza um usuário existente
     * Valida se o usuário existe e se o novo username não está em uso
     * @param id ID do usuário a ser atualizado
     * @param usuarioAtualizado dados atualizados do usuário
     * @return o usuário atualizado
     * @throws IllegalArgumentException se o usuário não existe ou username já está em uso
     */
    public Usuario atualizarUsuario(Long id, Usuario usuarioAtualizado) {
        // Busca o usuário existente
        Usuario usuarioExistente = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário com ID " + id + " não encontrado"));
        
        // Verifica se o username está sendo alterado
        if (!usuarioExistente.getUsername().equals(usuarioAtualizado.getUsername())) {
            // Valida se o novo username já existe
            if (usuarioRepository.existsByUsername(usuarioAtualizado.getUsername())) {
                throw new IllegalArgumentException("Username '" + usuarioAtualizado.getUsername() + "' já está em uso");
            }
        }
        
        // Atualiza os dados do usuário
        usuarioExistente.setNome(usuarioAtualizado.getNome());
        usuarioExistente.setUsername(usuarioAtualizado.getUsername());
        
        // Salva as alterações
        return usuarioRepository.save(usuarioExistente);
    }
    
    /**
     * Busca um usuário pelo ID
     * @param id ID do usuário
     * @return Optional contendo o usuário se encontrado
     */
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarUsuarioPorId(Long id) {
        return usuarioRepository.findById(id);
    }
    
    /**
     * Busca um usuário pelo username
     * @param username username do usuário
     * @return Optional contendo o usuário se encontrado
     */
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarUsuarioPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }
    
    /**
     * Lista todos os usuários
     * @return lista de todos os usuários
     */
    @Transactional(readOnly = true)
    public List<Usuario> listarTodosUsuarios() {
        return usuarioRepository.findAllOrderByNome();
    }
    
    /**
     * Busca usuários pelo nome (busca parcial)
     * @param nome parte do nome a ser buscado
     * @return lista de usuários que contêm o nome
     */
    @Transactional(readOnly = true)
    public List<Usuario> buscarUsuariosPorNome(String nome) {
        return usuarioRepository.findByNomeContainingIgnoreCase(nome);
    }
    
    /**
     * Verifica se um usuário existe
     * @param id ID do usuário
     * @return true se o usuário existe, false caso contrário
     */
    @Transactional(readOnly = true)
    public boolean usuarioExiste(Long id) {
        return usuarioRepository.existsById(id);
    }
    
    /**
     * Verifica se um username está disponível
     * @param username username a ser verificado
     * @return true se o username está disponível, false caso contrário
     */
    @Transactional(readOnly = true)
    public boolean usernameDisponivel(String username) {
        return !usuarioRepository.existsByUsername(username);
    }
    
    /**
     * Conta quantos posts um usuário possui
     * @param usuarioId ID do usuário
     * @return número de posts do usuário
     */
    @Transactional(readOnly = true)
    public Long contarPostsDoUsuario(Long usuarioId) {
        return usuarioRepository.countPostsByUsuario(usuarioId);
    }
    
    /**
     * Conta quantas curtidas um usuário deu
     * @param usuarioId ID do usuário
     * @return número de curtidas do usuário
     */
    @Transactional(readOnly = true)
    public Long contarCurtidasDoUsuario(Long usuarioId) {
        return usuarioRepository.countCurtidasByUsuario(usuarioId);
    }
}

