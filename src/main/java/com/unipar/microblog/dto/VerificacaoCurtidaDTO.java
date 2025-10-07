package com.unipar.microblog.dto;

/**
 * DTO para verificação de curtida
 * Projeto Unipar - Jefferson
 */
public class VerificacaoCurtidaDTO {
    private Long postId;
    private Long usuarioId;
    private boolean curtido;
    
    public VerificacaoCurtidaDTO() {}
    
    public VerificacaoCurtidaDTO(Long postId, Long usuarioId, boolean curtido) {
        this.postId = postId;
        this.usuarioId = usuarioId;
        this.curtido = curtido;
    }
    
    public Long getPostId() {
        return postId;
    }
    
    public void setPostId(Long postId) {
        this.postId = postId;
    }
    
    public Long getUsuarioId() {
        return usuarioId;
    }
    
    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
    
    public boolean isCurtido() {
        return curtido;
    }
    
    public void setCurtido(boolean curtido) {
        this.curtido = curtido;
    }
}


