package com.unipar.microblog.controller;

import com.unipar.microblog.dto.EstatisticasPostDTO;
import com.unipar.microblog.dto.PostPageDTO;
import com.unipar.microblog.entity.Post;
import com.unipar.microblog.service.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * Controller REST para operações com posts
 * Projeto Unipar - Jefferson
 * 
 * Este controller expõe endpoints para gerenciar posts do microblog
 * Implementa operações para criar posts e listar por ordem cronológica ou relevância
 */
@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "*") // Permite CORS para todas as origens
public class PostController {
    
    @Autowired
    private PostService postService;
    
    /**
     * Cria um novo post
     * Endpoint: POST /api/posts
     * @param post dados do post a ser criado (deve conter autor)
     * @return ResponseEntity com o post criado ou erro
     */
    @PostMapping
    public ResponseEntity<?> criarPost(@Valid @RequestBody Post post) {
        try {
            Post postCriado = postService.criarPost(post);
            return ResponseEntity.status(HttpStatus.CREATED).body(postCriado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Lista posts em ordem cronológica (mais recentes primeiro)
     * Endpoint: GET /api/posts/cronologico
     * @param page número da página (opcional, padrão: 0)
     * @param size tamanho da página (opcional, padrão: 10)
     * @return ResponseEntity com a página de posts ordenados cronologicamente
     */
    @GetMapping("/cronologico")
    public ResponseEntity<PostPageDTO> listarPostsCronologicos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        // Valida parâmetros de paginação
        if (page < 0) page = 0;
        if (size < 1) size = 10;
        if (size > 100) size = 100; // Limita o tamanho máximo da página
        
        Page<Post> posts = postService.listarPostsCronologicos(page, size);
        PostPageDTO postPageDTO = new PostPageDTO(posts);
        return ResponseEntity.ok(postPageDTO);
    }
    
    /**
     * Lista posts por relevância (mais curtidos primeiro)
     * Endpoint: GET /api/posts/relevancia
     * @param page número da página (opcional, padrão: 0)
     * @param size tamanho da página (opcional, padrão: 10)
     * @return ResponseEntity com a página de posts ordenados por relevância
     */
    @GetMapping("/relevancia")
    public ResponseEntity<PostPageDTO> listarPostsPorRelevancia(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        // Valida parâmetros de paginação
        if (page < 0) page = 0;
        if (size < 1) size = 10;
        if (size > 100) size = 100; // Limita o tamanho máximo da página
        
        Page<Post> posts = postService.listarPostsPorRelevancia(page, size);
        PostPageDTO postPageDTO = new PostPageDTO(posts);
        return ResponseEntity.ok(postPageDTO);
    }
    
    /**
     * Busca um post pelo ID
     * Endpoint: GET /api/posts/{id}
     * @param id ID do post
     * @return ResponseEntity com o post ou erro 404
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPostPorId(@PathVariable Long id) {
        Optional<Post> post = postService.buscarPostPorId(id);
        
        if (post.isPresent()) {
            return ResponseEntity.ok(post.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Lista posts de um autor específico
     * Endpoint: GET /api/posts/autor/{autorId}
     * @param autorId ID do autor
     * @param page número da página (opcional, padrão: 0)
     * @param size tamanho da página (opcional, padrão: 10)
     * @return ResponseEntity com a página de posts do autor
     */
    @GetMapping("/autor/{autorId}")
    public ResponseEntity<?> listarPostsPorAutor(
            @PathVariable Long autorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        // Valida parâmetros de paginação
        if (page < 0) page = 0;
        if (size < 1) size = 10;
        if (size > 100) size = 100;
        
        try {
            Page<Post> posts = postService.listarPostsPorAutor(autorId, page, size);
            return ResponseEntity.ok(posts);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    /**
     * Busca posts que contêm uma palavra específica
     * Endpoint: GET /api/posts/buscar?conteudo={conteudo}
     * @param conteudo palavra a ser buscada
     * @param page número da página (opcional, padrão: 0)
     * @param size tamanho da página (opcional, padrão: 10)
     * @return ResponseEntity com a página de posts encontrados
     */
    @GetMapping("/buscar")
    public ResponseEntity<Page<Post>> buscarPostsPorConteudo(
            @RequestParam String conteudo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        // Valida parâmetros de paginação
        if (page < 0) page = 0;
        if (size < 1) size = 10;
        if (size > 100) size = 100;
        
        Page<Post> posts = postService.buscarPostsPorConteudo(conteudo, page, size);
        return ResponseEntity.ok(posts);
    }
    
    /**
     * Busca o post mais curtido
     * Endpoint: GET /api/posts/mais-curtido
     * @return ResponseEntity com o post mais curtido ou erro 404
     */
    @GetMapping("/mais-curtido")
    public ResponseEntity<?> buscarPostMaisCurtido() {
        Optional<Post> post = postService.buscarPostMaisCurtido();
        
        if (post.isPresent()) {
            return ResponseEntity.ok(post.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Busca posts populares (com mais de X curtidas)
     * Endpoint: GET /api/posts/populares?minLikes={minLikes}
     * @param minLikes número mínimo de curtidas (opcional, padrão: 5)
     * @param page número da página (opcional, padrão: 0)
     * @param size tamanho da página (opcional, padrão: 10)
     * @return ResponseEntity com a página de posts populares
     */
    @GetMapping("/populares")
    public ResponseEntity<Page<Post>> buscarPostsPopulares(
            @RequestParam(defaultValue = "5") Long minLikes,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        // Valida parâmetros de paginação
        if (page < 0) page = 0;
        if (size < 1) size = 10;
        if (size > 100) size = 100;
        
        Page<Post> posts = postService.buscarPostsPopulares(minLikes, page, size);
        return ResponseEntity.ok(posts);
    }
    
    /**
     * Obtém estatísticas de um post
     * Endpoint: GET /api/posts/{id}/estatisticas
     * @param id ID do post
     * @return ResponseEntity com as estatísticas do post
     */
    @GetMapping("/{id}/estatisticas")
    public ResponseEntity<?> obterEstatisticasPost(@PathVariable Long id) {
        if (!postService.postExiste(id)) {
            return ResponseEntity.notFound().build();
        }
        
        Optional<Post> postOpt = postService.buscarPostPorId(id);
        if (postOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Post post = postOpt.get();
        
        // Cria um DTO com as estatísticas
        EstatisticasPostDTO estatisticas = new EstatisticasPostDTO(
            post.getLikesCount(), 
            post.getLikesCount(), 
            post.getLikesCount().doubleValue(), 
            post.getId(), 
            post.getLikesCount()
        );
        
        return ResponseEntity.ok(estatisticas);
    }
}
