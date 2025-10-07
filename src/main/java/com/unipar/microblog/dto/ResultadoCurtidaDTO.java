package com.unipar.microblog.dto;

/**
 * DTO para resultado de operações de curtida
 * Projeto Unipar - Jefferson
 * 
 * Este DTO contém informações sobre o resultado de uma operação de curtida
 */
public class ResultadoCurtidaDTO {
    
    private boolean sucesso;
    private String mensagem;
    private boolean curtido;
    private Long totalCurtidas;
    private Long postId;
    private Long usuarioId;
    
    // Construtor padrão
    public ResultadoCurtidaDTO() {}
    
    // Construtor com parâmetros
    public ResultadoCurtidaDTO(boolean sucesso, String mensagem, boolean curtido, 
                              Long totalCurtidas, Long postId, Long usuarioId) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
        this.curtido = curtido;
        this.totalCurtidas = totalCurtidas;
        this.postId = postId;
        this.usuarioId = usuarioId;
    }
    
    // Getters e Setters
    public boolean isSucesso() {
        return sucesso;
    }
    
    public void setSucesso(boolean sucesso) {
        this.sucesso = sucesso;
    }
    
    public String getMensagem() {
        return mensagem;
    }
    
    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
    
    public boolean isCurtido() {
        return curtido;
    }
    
    public void setCurtido(boolean curtido) {
        this.curtido = curtido;
    }
    
    public Long getTotalCurtidas() {
        return totalCurtidas;
    }
    
    public void setTotalCurtidas(Long totalCurtidas) {
        this.totalCurtidas = totalCurtidas;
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
    
    @Override
    public String toString() {
        return "ResultadoCurtidaDTO{" +
                "sucesso=" + sucesso +
                ", mensagem='" + mensagem + '\'' +
                ", curtido=" + curtido +
                ", totalCurtidas=" + totalCurtidas +
                ", postId=" + postId +
                ", usuarioId=" + usuarioId +
                '}';
    }
}
