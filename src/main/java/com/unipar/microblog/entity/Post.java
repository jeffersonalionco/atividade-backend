package com.unipar.microblog.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Post - Representa um post do microblog
 * Projeto Unipar - Jefferson
 * 
 * Esta entidade armazena o conteúdo do post, autor, data de criação e contador de curtidas
 * Um post pertence a um usuário e pode ter múltiplas curtidas
 */
@Entity
@Table(name = "posts")
public class Post {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Conteúdo é obrigatório")
    @Size(max = 280, message = "Conteúdo deve ter no máximo 280 caracteres")
    @Column(nullable = false, length = 280)
    private String conteudo;
    
    // Relacionamento Many-to-One com Usuario
    // Múltiplos posts podem pertencer a um usuário
    // @JoinColumn define a coluna de chave estrangeira na tabela posts
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id", nullable = false)
    private Usuario autor;
    
    // Data e hora de criação do post
    // @Column(updatable = false) impede que a data seja alterada após criação
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    // Contador de curtidas - inicia em 0 e é incrementado/decrementado
    @Column(name = "likes_count", nullable = false)
    private Long likesCount = 0L;
    
    // Relacionamento One-to-Many com Curtida
    // Um post pode ter múltiplas curtidas
    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Curtida> curtidas = new ArrayList<>();
    
    // Construtor padrão necessário para JPA
    public Post() {}
    
    // Construtor com parâmetros para facilitar criação de posts
    public Post(String conteudo, Usuario autor) {
        this.conteudo = conteudo;
        this.autor = autor;
        this.createdAt = LocalDateTime.now();
        this.likesCount = 0L;
    }
    
    // Método executado antes de persistir no banco
    // Define automaticamente a data de criação
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (likesCount == null) {
            likesCount = 0L;
        }
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getConteudo() {
        return conteudo;
    }
    
    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }
    
    public Usuario getAutor() {
        return autor;
    }
    
    public void setAutor(Usuario autor) {
        this.autor = autor;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public Long getLikesCount() {
        return likesCount;
    }
    
    public void setLikesCount(Long likesCount) {
        this.likesCount = likesCount;
    }
    
    public List<Curtida> getCurtidas() {
        return curtidas;
    }
    
    public void setCurtidas(List<Curtida> curtidas) {
        this.curtidas = curtidas;
    }
    
    // Método para incrementar o contador de curtidas
    public void incrementarLikes() {
        this.likesCount++;
    }
    
    // Método para decrementar o contador de curtidas
    public void decrementarLikes() {
        if (this.likesCount > 0) {
            this.likesCount--;
        }
    }
    
    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", conteudo='" + conteudo + '\'' +
                ", autor=" + (autor != null ? autor.getUsername() : "null") +
                ", createdAt=" + createdAt +
                ", likesCount=" + likesCount +
                '}';
    }
}
