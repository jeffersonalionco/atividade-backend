package com.unipar.microblog.controller;

import com.unipar.microblog.dto.ContadorCurtidasDTO;
import com.unipar.microblog.dto.EstatisticasCurtidasDTO;
import com.unipar.microblog.dto.ResultadoCurtidaDTO;
import com.unipar.microblog.dto.VerificacaoCurtidaDTO;
import com.unipar.microblog.entity.Curtida;
import com.unipar.microblog.service.CurtidaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para operações com curtidas
 * Projeto Unipar - Jefferson
 * 
 * Este controller expõe endpoints para gerenciar curtidas do microblog
 * Implementa operações para curtir e remover curtidas de posts
 */
@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "*") // Permite CORS para todas as origens
public class CurtidaController {
    
    @Autowired
    private CurtidaService curtidaService;
    
    /**
     * Adiciona uma curtida a um post
     * Endpoint: POST /api/posts/{postId}/curtir/{usuarioId}
     * Regra de negócio: um usuário só pode curtir um post uma vez
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @return ResponseEntity com a curtida criada ou erro
     */
    @PostMapping("/{postId}/curtir/{usuarioId}")
    public ResponseEntity<?> curtirPost(@PathVariable Long postId, @PathVariable Long usuarioId) {
        try {
            Curtida curtida = curtidaService.curtirPost(postId, usuarioId);
            return ResponseEntity.status(HttpStatus.CREATED).body(curtida);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Remove uma curtida de um post
     * Endpoint: DELETE /api/posts/{postId}/curtir/{usuarioId}
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @return ResponseEntity com sucesso ou erro
     */
    @DeleteMapping("/{postId}/curtir/{usuarioId}")
    public ResponseEntity<?> removerCurtida(@PathVariable Long postId, @PathVariable Long usuarioId) {
        try {
            curtidaService.removerCurtida(postId, usuarioId);
            return ResponseEntity.ok().body("Curtida removida com sucesso");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Alterna o estado de curtida de um post
     * Se o usuário já curtiu, remove a curtida; se não curtiu, adiciona
     * Endpoint: PUT /api/posts/{postId}/curtir/{usuarioId}
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @return ResponseEntity com o estado da curtida (true = curtido, false = não curtido)
     */
    @PutMapping("/{postId}/curtir/{usuarioId}")
    public ResponseEntity<?> alternarCurtida(@PathVariable Long postId, @PathVariable Long usuarioId) {
        try {
            boolean curtido = curtidaService.alternarCurtida(postId, usuarioId);
            
            // Cria um DTO com o resultado
            ResultadoCurtidaDTO resultado = new ResultadoCurtidaDTO(
                true,
                curtido ? "Post curtido com sucesso!" : "Post descurtido com sucesso!",
                curtido,
                0L, // totalCurtidas será calculado pelo frontend
                postId,
                usuarioId
            );
            
            return ResponseEntity.ok(resultado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Verifica se um usuário curtiu um post
     * Endpoint: GET /api/posts/{postId}/curtir/{usuarioId}
     * @param postId ID do post
     * @param usuarioId ID do usuário
     * @return ResponseEntity com true se curtiu, false caso contrário
     */
    @GetMapping("/{postId}/curtir/{usuarioId}")
    public ResponseEntity<?> verificarCurtida(@PathVariable Long postId, @PathVariable Long usuarioId) {
        try {
            boolean curtido = curtidaService.usuarioCurtiuPost(postId, usuarioId);
            
            // Cria um DTO com o resultado
            VerificacaoCurtidaDTO resultado = new VerificacaoCurtidaDTO(postId, usuarioId, curtido);
            
            return ResponseEntity.ok(resultado);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Conta quantas curtidas um post possui
     * Endpoint: GET /api/posts/{postId}/curtidas/count
     * @param postId ID do post
     * @return ResponseEntity com o número de curtidas
     */
    @GetMapping("/{postId}/curtidas/count")
    public ResponseEntity<?> contarCurtidasDoPost(@PathVariable Long postId) {
        try {
            Long count = curtidaService.contarCurtidasDoPost(postId);
            
            // Cria um DTO com o resultado
            ContadorCurtidasDTO resultado = new ContadorCurtidasDTO(postId, count);
            
            return ResponseEntity.ok(resultado);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Lista todas as curtidas de um post
     * Endpoint: GET /api/posts/{postId}/curtidas
     * @param postId ID do post
     * @return ResponseEntity com a lista de curtidas
     */
    @GetMapping("/{postId}/curtidas")
    public ResponseEntity<?> listarCurtidasDoPost(@PathVariable Long postId) {
        try {
            List<Curtida> curtidas = curtidaService.listarCurtidasDoPost(postId);
            return ResponseEntity.ok(curtidas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Lista todas as curtidas de um usuário
     * Endpoint: GET /api/usuarios/{usuarioId}/curtidas
     * @param usuarioId ID do usuário
     * @return ResponseEntity com a lista de curtidas
     */
    @GetMapping("/usuarios/{usuarioId}/curtidas")
    public ResponseEntity<?> listarCurtidasDoUsuario(@PathVariable Long usuarioId) {
        try {
            List<Curtida> curtidas = curtidaService.listarCurtidasDoUsuario(usuarioId);
            return ResponseEntity.ok(curtidas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Lista curtidas recentes (últimas 24 horas)
     * Endpoint: GET /api/curtidas/recentes
     * @return ResponseEntity com a lista de curtidas recentes
     */
    @GetMapping("/curtidas/recentes")
    public ResponseEntity<?> listarCurtidasRecentes() {
        try {
            List<Curtida> curtidas = curtidaService.listarCurtidasRecentes();
            return ResponseEntity.ok(curtidas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Obtém estatísticas de curtidas de um usuário
     * Endpoint: GET /api/usuarios/{usuarioId}/curtidas/estatisticas
     * @param usuarioId ID do usuário
     * @return ResponseEntity com as estatísticas de curtidas
     */
    @GetMapping("/usuarios/{usuarioId}/curtidas/estatisticas")
    public ResponseEntity<?> obterEstatisticasCurtidasUsuario(@PathVariable Long usuarioId) {
        try {
            Long totalCurtidas = curtidaService.contarCurtidasDoUsuario(usuarioId);
            List<Long> postsMaisCurtidos = curtidaService.listarPostsMaisCurtidosPorUsuario(usuarioId);
            
            // Cria um DTO com as estatísticas
            EstatisticasCurtidasDTO estatisticas = new EstatisticasCurtidasDTO(usuarioId, totalCurtidas, postsMaisCurtidos);
            
            return ResponseEntity.ok(estatisticas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
}
