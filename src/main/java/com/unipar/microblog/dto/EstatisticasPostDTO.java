package com.unipar.microblog.dto;

/**
 * DTO para estatísticas de posts
 * Projeto Unipar - Jefferson
 * 
 * Este DTO contém informações estatísticas sobre posts
 */
public class EstatisticasPostDTO {
    
    private Long totalPosts;
    private Long totalCurtidas;
    private Double mediaCurtidasPorPost;
    private Long postMaisCurtido;
    private Long curtidasPostMaisCurtido;
    
    // Construtor padrão
    public EstatisticasPostDTO() {}
    
    // Construtor com parâmetros
    public EstatisticasPostDTO(Long totalPosts, Long totalCurtidas, Double mediaCurtidasPorPost, 
                              Long postMaisCurtido, Long curtidasPostMaisCurtido) {
        this.totalPosts = totalPosts;
        this.totalCurtidas = totalCurtidas;
        this.mediaCurtidasPorPost = mediaCurtidasPorPost;
        this.postMaisCurtido = postMaisCurtido;
        this.curtidasPostMaisCurtido = curtidasPostMaisCurtido;
    }
    
    // Getters e Setters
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
    
    public Double getMediaCurtidasPorPost() {
        return mediaCurtidasPorPost;
    }
    
    public void setMediaCurtidasPorPost(Double mediaCurtidasPorPost) {
        this.mediaCurtidasPorPost = mediaCurtidasPorPost;
    }
    
    public Long getPostMaisCurtido() {
        return postMaisCurtido;
    }
    
    public void setPostMaisCurtido(Long postMaisCurtido) {
        this.postMaisCurtido = postMaisCurtido;
    }
    
    public Long getCurtidasPostMaisCurtido() {
        return curtidasPostMaisCurtido;
    }
    
    public void setCurtidasPostMaisCurtido(Long curtidasPostMaisCurtido) {
        this.curtidasPostMaisCurtido = curtidasPostMaisCurtido;
    }
    
    @Override
    public String toString() {
        return "EstatisticasPostDTO{" +
                "totalPosts=" + totalPosts +
                ", totalCurtidas=" + totalCurtidas +
                ", mediaCurtidasPorPost=" + mediaCurtidasPorPost +
                ", postMaisCurtido=" + postMaisCurtido +
                ", curtidasPostMaisCurtido=" + curtidasPostMaisCurtido +
                '}';
    }
}
