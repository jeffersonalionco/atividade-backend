package com.unipar.microblog.dto;

import java.util.List;

/**
 * DTO para estatísticas de curtidas
 * Projeto Unipar - Jefferson
 */
public class EstatisticasCurtidasDTO {
    private Long usuarioId;
    private Long totalCurtidas;
    private List<Long> postsMaisCurtidos;
    
    public EstatisticasCurtidasDTO() {}
    
    public EstatisticasCurtidasDTO(Long usuarioId, Long totalCurtidas, List<Long> postsMaisCurtidos) {
        this.usuarioId = usuarioId;
        this.totalCurtidas = totalCurtidas;
        this.postsMaisCurtidos = postsMaisCurtidos;
    }
    
    public Long getUsuarioId() {
        return usuarioId;
    }
    
    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
    
    public Long getTotalCurtidas() {
        return totalCurtidas;
    }
    
    public void setTotalCurtidas(Long totalCurtidas) {
        this.totalCurtidas = totalCurtidas;
    }
    
    public List<Long> getPostsMaisCurtidos() {
        return postsMaisCurtidos;
    }
    
    public void setPostsMaisCurtidos(List<Long> postsMaisCurtidos) {
        this.postsMaisCurtidos = postsMaisCurtidos;
    }
}


