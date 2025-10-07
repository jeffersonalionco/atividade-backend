package com.unipar.microblog.dto;

import com.unipar.microblog.entity.Post;
import com.unipar.microblog.entity.Usuario;

import java.time.LocalDateTime;

/**
 * DTO para posts
 * Projeto Unipar - Jefferson
 * 
 * Este DTO contém informações básicas do post sem referências circulares
 */
public class PostDTO {
    
    private Long id;
    private String conteudo;
    private UsuarioDTO autor;
    private LocalDateTime createdAt;
    private Long likesCount;
    
    // Construtor padrão
    public PostDTO() {}
    
    // Construtor a partir de Post
    public PostDTO(Post post) {
        this.id = post.getId();
        this.conteudo = post.getConteudo();
        this.autor = new UsuarioDTO(post.getAutor());
        this.createdAt = post.getCreatedAt();
        this.likesCount = post.getLikesCount();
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
    
    public UsuarioDTO getAutor() {
        return autor;
    }
    
    public void setAutor(UsuarioDTO autor) {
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
    
    @Override
    public String toString() {
        return "PostDTO{" +
                "id=" + id +
                ", conteudo='" + conteudo + '\'' +
                ", autor=" + autor +
                ", createdAt=" + createdAt +
                ", likesCount=" + likesCount +
                '}';
    }
}
