package com.unipar.microblog.repository;

import com.unipar.microblog.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositório para a entidade Usuario
 * Projeto Unipar - Jefferson
 * 
 * Interface que estende JpaRepository para operações CRUD básicas
 * e define métodos customizados para consultas específicas
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    /**
     * Busca um usuário pelo username
     * @param username o username do usuário
     * @return Optional contendo o usuário se encontrado
     */
    Optional<Usuario> findByUsername(String username);
    
    /**
     * Verifica se existe um usuário com o username informado
     * @param username o username a ser verificado
     * @return true se o username já existe, false caso contrário
     */
    boolean existsByUsername(String username);
    
    /**
     * Busca usuários pelo nome (busca parcial, case insensitive)
     * @param nome parte do nome a ser buscado
     * @return lista de usuários que contêm o nome informado
     */
    @Query("SELECT u FROM Usuario u WHERE LOWER(u.nome) LIKE LOWER(CONCAT('%', :nome, '%'))")
    List<Usuario> findByNomeContainingIgnoreCase(@Param("nome") String nome);
    
    /**
     * Busca usuários ordenados por nome
     * @return lista de usuários ordenados alfabeticamente por nome
     */
    @Query("SELECT u FROM Usuario u ORDER BY u.nome ASC")
    List<Usuario> findAllOrderByNome();
    
    /**
     * Conta quantos posts um usuário possui
     * @param usuarioId ID do usuário
     * @return número de posts do usuário
     */
    @Query("SELECT COUNT(p) FROM Post p WHERE p.autor.id = :usuarioId")
    Long countPostsByUsuario(@Param("usuarioId") Long usuarioId);
    
    /**
     * Conta quantas curtidas um usuário deu
     * @param usuarioId ID do usuário
     * @return número de curtidas do usuário
     */
    @Query("SELECT COUNT(c) FROM Curtida c WHERE c.usuario.id = :usuarioId")
    Long countCurtidasByUsuario(@Param("usuarioId") Long usuarioId);
}

