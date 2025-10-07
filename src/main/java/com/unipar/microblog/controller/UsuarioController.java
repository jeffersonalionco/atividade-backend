package com.unipar.microblog.controller;

import com.unipar.microblog.dto.EstatisticasUsuarioDTO;
import com.unipar.microblog.entity.Usuario;
import com.unipar.microblog.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controller REST para operações com usuários
 * Projeto Unipar - Jefferson
 * 
 * Este controller expõe endpoints para gerenciar usuários do microblog
 * Implementa as operações CRUD básicas para usuários
 */
@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*") // Permite CORS para todas as origens
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    /**
     * Cria um novo usuário
     * Endpoint: POST /api/usuarios
     * @param usuario dados do usuário a ser criado
     * @return ResponseEntity com o usuário criado ou erro
     */
    @PostMapping
    public ResponseEntity<?> criarUsuario(@Valid @RequestBody Usuario usuario) {
        try {
            Usuario usuarioCriado = usuarioService.criarUsuario(usuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(usuarioCriado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Atualiza um usuário existente
     * Endpoint: PUT /api/usuarios
     * @param usuario dados atualizados do usuário (deve conter o ID)
     * @return ResponseEntity com o usuário atualizado ou erro
     */
    @PutMapping
    public ResponseEntity<?> atualizarUsuario(@Valid @RequestBody Usuario usuario) {
        try {
            if (usuario.getId() == null) {
                return ResponseEntity.badRequest().body("ID do usuário é obrigatório para atualização");
            }
            
            Usuario usuarioAtualizado = usuarioService.atualizarUsuario(usuario.getId(), usuario);
            return ResponseEntity.ok(usuarioAtualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Lista todos os usuários
     * Endpoint: GET /api/usuarios
     * @return ResponseEntity com a lista de usuários
     */
    @GetMapping
    public ResponseEntity<List<Usuario>> listarTodosUsuarios() {
        List<Usuario> usuarios = usuarioService.listarTodosUsuarios();
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Busca um usuário pelo ID
     * Endpoint: GET /api/usuarios/{id}
     * @param id ID do usuário
     * @return ResponseEntity com o usuário ou erro 404
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarUsuarioPorId(@PathVariable Long id) {
        Optional<Usuario> usuario = usuarioService.buscarUsuarioPorId(id);
        
        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Busca um usuário pelo username
     * Endpoint: GET /api/usuarios/username/{username}
     * @param username username do usuário
     * @return ResponseEntity com o usuário ou erro 404
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<?> buscarUsuarioPorUsername(@PathVariable String username) {
        Optional<Usuario> usuario = usuarioService.buscarUsuarioPorUsername(username);
        
        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Busca usuários pelo nome (busca parcial)
     * Endpoint: GET /api/usuarios/buscar?nome={nome}
     * @param nome parte do nome a ser buscado
     * @return ResponseEntity com a lista de usuários encontrados
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Usuario>> buscarUsuariosPorNome(@RequestParam String nome) {
        List<Usuario> usuarios = usuarioService.buscarUsuariosPorNome(nome);
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Verifica se um username está disponível
     * Endpoint: GET /api/usuarios/username-disponivel/{username}
     * @param username username a ser verificado
     * @return ResponseEntity com true se disponível, false caso contrário
     */
    @GetMapping("/username-disponivel/{username}")
    public ResponseEntity<Boolean> verificarUsernameDisponivel(@PathVariable String username) {
        boolean disponivel = usuarioService.usernameDisponivel(username);
        return ResponseEntity.ok(disponivel);
    }
    
    /**
     * Obtém estatísticas de um usuário
     * Endpoint: GET /api/usuarios/{id}/estatisticas
     * @param id ID do usuário
     * @return ResponseEntity com as estatísticas do usuário
     */
    @GetMapping("/{id}/estatisticas")
    public ResponseEntity<?> obterEstatisticasUsuario(@PathVariable Long id) {
        if (!usuarioService.usuarioExiste(id)) {
            return ResponseEntity.notFound().build();
        }
        
        Long totalPosts = usuarioService.contarPostsDoUsuario(id);
        Long totalCurtidas = usuarioService.contarCurtidasDoUsuario(id);
        
        // Cria um DTO com as estatísticas
        EstatisticasUsuarioDTO estatisticas = new EstatisticasUsuarioDTO(id, totalPosts, totalCurtidas);
        
        return ResponseEntity.ok(estatisticas);
    }
}
