package com.unipar.microblog.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Entidade Curtida - Representa uma curtida de um usuário em um post
 * Projeto Unipar - Jefferson
 * 
 * Esta entidade registra quando um usuário curte um post
 * Regra de negócio: um usuário só pode curtir um post uma vez
 */
@Entity
@Table(name = "curtidas")
public class Curtida {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Relacionamento Many-to-One com Post
    // Múltiplas curtidas podem pertencer a um post
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", nullable = false)
    @JsonIgnore
    private Post post;
    
    // Relacionamento Many-to-One com Usuario
    // Múltiplas curtidas podem pertencer a um usuário
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    @JsonIgnore
    private Usuario usuario;
    
    // Data e hora da curtida
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    // Construtor padrão necessário para JPA
    public Curtida() {}
    
    // Construtor com parâmetros para facilitar criação de curtidas
    public Curtida(Post post, Usuario usuario) {
        this.post = post;
        this.usuario = usuario;
        this.createdAt = LocalDateTime.now();
    }
    
    // Método executado antes de persistir no banco
    // Define automaticamente a data de criação
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Post getPost() {
        return post;
    }
    
    public void setPost(Post post) {
        this.post = post;
    }
    
    public Usuario getUsuario() {
        return usuario;
    }
    
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    @Override
    public String toString() {
        return "Curtida{" +
                "id=" + id +
                ", post=" + (post != null ? post.getId() : "null") +
                ", usuario=" + (usuario != null ? usuario.getUsername() : "null") +
                ", createdAt=" + createdAt +
                '}';
    }
}
