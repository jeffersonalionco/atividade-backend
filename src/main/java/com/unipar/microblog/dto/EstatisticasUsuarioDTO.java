package com.unipar.microblog.dto;

/**
 * DTO para estatísticas de usuário
 * Projeto Unipar - Jefferson
 */
public class EstatisticasUsuarioDTO {
    private Long usuarioId;
    private Long totalPosts;
    private Long totalCurtidas;
    
    public EstatisticasUsuarioDTO() {}
    
    public EstatisticasUsuarioDTO(Long usuarioId, Long totalPosts, Long totalCurtidas) {
        this.usuarioId = usuarioId;
        this.totalPosts = totalPosts;
        this.totalCurtidas = totalCurtidas;
    }
    
    public Long getUsuarioId() {
        return usuarioId;
    }
    
    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
    
    public Long getTotalPosts() {
        return totalPosts;
    }
    
    public void setTotalPosts(Long totalPosts) {
        this.totalPosts = totalPosts;
    }
    
    public Long getTotalCurtidas() {
        return totalCurtidas;
    }
    
    public void setTotalCurtidas(Long totalCurtidas) {
        this.totalCurtidas = totalCurtidas;
    }
}

