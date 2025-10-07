package com.unipar.microblog.dto;

import com.unipar.microblog.entity.Usuario;

/**
 * DTO para usuários
 * Projeto Unipar - Jefferson
 * 
 * Este DTO contém informações básicas do usuário sem referências circulares
 */
public class UsuarioDTO {
    
    private Long id;
    private String nome;
    private String username;
    
    // Construtor padrão
    public UsuarioDTO() {}
    
    // Construtor a partir de Usuario
    public UsuarioDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.nome = usuario.getNome();
        this.username = usuario.getUsername();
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
    
    @Override
    public String toString() {
        return "UsuarioDTO{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", username='" + username + '\'' +
                '}';
    }
}
