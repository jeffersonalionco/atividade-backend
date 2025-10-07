package com.unipar.microblog.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Usuario - Representa um usuário do microblog
 * Projeto Unipar - Jefferson
 * 
 * Esta entidade armazena informações básicas do usuário como nome e username
 * Um usuário pode ter múltiplos posts e múltiplas curtidas
 */
@Entity
@Table(name = "usuarios")
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;
    
    @NotBlank(message = "Username é obrigatório")
    @Size(min = 3, max = 50, message = "Username deve ter entre 3 e 50 caracteres")
    @Column(unique = true, nullable = false, length = 50)
    private String username;
    
    // Relacionamento One-to-Many com Post
    // Um usuário pode ter múltiplos posts
    // mappedBy = "autor" indica que o relacionamento é gerenciado pela entidade Post
    // cascade = CascadeType.ALL permite operações em cascata (salvar, atualizar, deletar)
    // fetch = FetchType.LAZY carrega os posts apenas quando necessário
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Post> posts = new ArrayList<>();
    
    // Relacionamento One-to-Many com Curtida
    // Um usuário pode ter múltiplas curtidas
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Curtida> curtidas = new ArrayList<>();
    
    // Construtor padrão necessário para JPA
    public Usuario() {}
    
    // Construtor com parâmetros para facilitar criação de usuários
    public Usuario(String nome, String username) {
        this.nome = nome;
        this.username = username;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public List<Post> getPosts() {
        return posts;
    }
    
    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }
    
    public List<Curtida> getCurtidas() {
        return curtidas;
    }
    
    public void setCurtidas(List<Curtida> curtidas) {
        this.curtidas = curtidas;
    }
    
    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", username='" + username + '\'' +
                '}';
    }
}
