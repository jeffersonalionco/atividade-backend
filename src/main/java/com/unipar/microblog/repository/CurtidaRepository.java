package com.unipar.microblog.repository;

import com.unipar.microblog.entity.Curtida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositório para a entidade Curtida
 * Projeto Unipar - Jefferson
 * 
 * Interface que estende JpaRepository para operações CRUD básicas
 * e define métodos customizados para consultas específicas
 */
@Repository
public interface CurtidaRepository extends JpaRepository<Curtida, Long> {
    
    /**
     * Verifica se um usuário já curtiu um post específico
     * Regra de negócio: um usuário só pode curtir um post uma vez
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @return true se o usuário já curtiu o post, false caso contrário
     */
    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Curtida c WHERE c.post.id = :postId AND c.usuario.id = :usuarioId")
    boolean existsByPostIdAndUsuarioId(@Param("postId") Long postId, @Param("usuarioId") Long usuarioId);
    
    /**
     * Busca a curtida específica de um usuário em um post
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @return Optional contendo a curtida se encontrada
     */
    @Query("SELECT c FROM Curtida c WHERE c.post.id = :postId AND c.usuario.id = :usuarioId")
    Optional<Curtida> findByPostIdAndUsuarioId(@Param("postId") Long postId, @Param("usuarioId") Long usuarioId);
    
    /**
     * Conta quantas curtidas um post possui
     * @param postId ID do post
     * @return número de curtidas do post
     */
    @Query("SELECT COUNT(c) FROM Curtida c WHERE c.post.id = :postId")
    Long countByPostId(@Param("postId") Long postId);
    
    /**
     * Conta quantas curtidas um usuário deu
     * @param usuarioId ID do usuário
     * @return número de curtidas do usuário
     */
    @Query("SELECT COUNT(c) FROM Curtida c WHERE c.usuario.id = :usuarioId")
    Long countByUsuarioId(@Param("usuarioId") Long usuarioId);
    
    /**
     * Busca todas as curtidas de um post
     * @param postId ID do post
     * @return lista de curtidas do post
     */
    @Query("SELECT c FROM Curtida c WHERE c.post.id = :postId ORDER BY c.createdAt DESC")
    List<Curtida> findByPostId(@Param("postId") Long postId);
    
    /**
     * Busca todas as curtidas de um usuário
     * @param usuarioId ID do usuário
     * @return lista de curtidas do usuário
     */
    @Query("SELECT c FROM Curtida c WHERE c.usuario.id = :usuarioId ORDER BY c.createdAt DESC")
    List<Curtida> findByUsuarioId(@Param("usuarioId") Long usuarioId);
    
    /**
     * Busca curtidas recentes (últimas 24 horas)
     * @return lista de curtidas recentes
     */
    @Query("SELECT c FROM Curtida c WHERE c.createdAt >= :dataLimite ORDER BY c.createdAt DESC")
    List<Curtida> findRecentCurtidas(@Param("dataLimite") java.time.LocalDateTime dataLimite);
    
    /**
     * Busca os posts mais curtidos por um usuário
     * @param usuarioId ID do usuário
     * @return lista de IDs dos posts mais curtidos pelo usuário
     */
    @Query("SELECT c.post.id FROM Curtida c WHERE c.usuario.id = :usuarioId GROUP BY c.post.id ORDER BY COUNT(c) DESC")
    List<Long> findMostLikedPostsByUsuario(@Param("usuarioId") Long usuarioId);
}
