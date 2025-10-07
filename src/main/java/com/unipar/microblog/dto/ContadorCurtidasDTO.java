package com.unipar.microblog.dto;

/**
 * DTO para contador de curtidas
 * Projeto Unipar - Jefferson
 */
public class ContadorCurtidasDTO {
    private Long postId;
    private Long totalCurtidas;
    
    public ContadorCurtidasDTO() {}
    
    public ContadorCurtidasDTO(Long postId, Long totalCurtidas) {
        this.postId = postId;
        this.totalCurtidas = totalCurtidas;
    }
    
    public Long getPostId() {
        return postId;
    }
    
    public void setPostId(Long postId) {
        this.postId = postId;
    }
    
    public Long getTotalCurtidas() {
        return totalCurtidas;
    }
    
    public void setTotalCurtidas(Long totalCurtidas) {
        this.totalCurtidas = totalCurtidas;
    }
}


