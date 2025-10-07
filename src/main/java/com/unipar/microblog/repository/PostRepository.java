package com.unipar.microblog.repository;

import com.unipar.microblog.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositório para a entidade Post
 * Projeto Unipar - Jefferson
 * 
 * Interface que estende JpaRepository para operações CRUD básicas
 * e define métodos customizados para consultas específicas
 */
@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    
    /**
     * Busca posts ordenados por data de criação (mais recentes primeiro)
     * @param pageable objeto para paginação
     * @return página de posts ordenados cronologicamente
     */
    @Query("SELECT p FROM Post p ORDER BY p.createdAt DESC")
    Page<Post> findAllOrderByCreatedAtDesc(Pageable pageable);
    
    /**
     * Busca posts ordenados por número de curtidas (mais curtidos primeiro)
     * @param pageable objeto para paginação
     * @return página de posts ordenados por relevância
     */
    @Query("SELECT p FROM Post p ORDER BY p.likesCount DESC, p.createdAt DESC")
    Page<Post> findAllOrderByLikesCountDesc(Pageable pageable);
    
    /**
     * Busca posts de um usuário específico ordenados por data
     * @param autorId ID do autor
     * @param pageable objeto para paginação
     * @return página de posts do autor
     */
    @Query("SELECT p FROM Post p WHERE p.autor.id = :autorId ORDER BY p.createdAt DESC")
    Page<Post> findByAutorIdOrderByCreatedAtDesc(@Param("autorId") Long autorId, Pageable pageable);
    
    /**
     * Busca posts que contêm uma palavra específica no conteúdo
     * @param conteudo palavra a ser buscada
     * @param pageable objeto para paginação
     * @return página de posts que contêm a palavra
     */
    @Query("SELECT p FROM Post p WHERE LOWER(p.conteudo) LIKE LOWER(CONCAT('%', :conteudo, '%')) ORDER BY p.createdAt DESC")
    Page<Post> findByConteudoContainingIgnoreCase(@Param("conteudo") String conteudo, Pageable pageable);
    
    /**
     * Conta quantos posts um usuário possui
     * @param autorId ID do autor
     * @return número de posts do autor
     */
    @Query("SELECT COUNT(p) FROM Post p WHERE p.autor.id = :autorId")
    Long countByAutorId(@Param("autorId") Long autorId);
    
    /**
     * Busca o post mais curtido
     * @return Optional contendo o post com mais curtidas
     */
    @Query("SELECT p FROM Post p ORDER BY p.likesCount DESC, p.createdAt DESC")
    Optional<Post> findTopByOrderByLikesCountDesc();
    
    /**
     * Busca posts com mais de X curtidas
     * @param minLikes número mínimo de curtidas
     * @param pageable objeto para paginação
     * @return página de posts populares
     */
    @Query("SELECT p FROM Post p WHERE p.likesCount >= :minLikes ORDER BY p.likesCount DESC")
    Page<Post> findPostsWithMinLikes(@Param("minLikes") Long minLikes, Pageable pageable);
    
    /**
     * Busca todos os posts sem paginação (para operações internas)
     * @return lista de todos os posts ordenados por data
     */
    @Query("SELECT p FROM Post p ORDER BY p.createdAt DESC")
    List<Post> findAllOrderByCreatedAtDesc();
}

