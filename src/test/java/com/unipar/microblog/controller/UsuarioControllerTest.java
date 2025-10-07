package com.unipar.microblog.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.unipar.microblog.entity.Usuario;
import com.unipar.microblog.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes para o UsuarioController
 * Projeto Unipar - Jefferson
 * 
 * Esta classe contém testes para verificar se os endpoints
 * do controller de usuários estão funcionando corretamente
 */
@WebMvcTest(UsuarioController.class)
@ActiveProfiles("test")
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UsuarioService usuarioService;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Teste para criar um usuário com sucesso
     * Verifica se o endpoint POST /api/usuarios funciona corretamente
     */
    @Test
    void criarUsuario_Sucesso() throws Exception {
        // Arrange - Preparar dados de teste
        Usuario usuario = new Usuario("Jefferson Silva", "jefferson_unipar");
        usuario.setId(1L);
        
        when(usuarioService.criarUsuario(any(Usuario.class))).thenReturn(usuario);

        // Act & Assert - Executar e verificar
        mockMvc.perform(post("/api/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuario)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Jefferson Silva"))
                .andExpect(jsonPath("$.username").value("jefferson_unipar"));
    }

    /**
     * Teste para listar todos os usuários
     * Verifica se o endpoint GET /api/usuarios funciona corretamente
     */
    @Test
    void listarTodosUsuarios_Sucesso() throws Exception {
        // Arrange - Preparar dados de teste
        Usuario usuario1 = new Usuario("Jefferson Silva", "jefferson_unipar");
        usuario1.setId(1L);
        
        Usuario usuario2 = new Usuario("Maria Santos", "maria_unipar");
        usuario2.setId(2L);
        
        List<Usuario> usuarios = Arrays.asList(usuario1, usuario2);
        
        when(usuarioService.listarTodosUsuarios()).thenReturn(usuarios);

        // Act & Assert - Executar e verificar
        mockMvc.perform(get("/api/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nome").value("Jefferson Silva"))
                .andExpect(jsonPath("$[1].nome").value("Maria Santos"));
    }

    /**
     * Teste para buscar usuário por ID
     * Verifica se o endpoint GET /api/usuarios/{id} funciona corretamente
     */
    @Test
    void buscarUsuarioPorId_Sucesso() throws Exception {
        // Arrange - Preparar dados de teste
        Usuario usuario = new Usuario("Jefferson Silva", "jefferson_unipar");
        usuario.setId(1L);
        
        when(usuarioService.buscarUsuarioPorId(1L)).thenReturn(Optional.of(usuario));

        // Act & Assert - Executar e verificar
        mockMvc.perform(get("/api/usuarios/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Jefferson Silva"))
                .andExpect(jsonPath("$.username").value("jefferson_unipar"));
    }

    /**
     * Teste para buscar usuário por ID inexistente
     * Verifica se o endpoint retorna 404 quando o usuário não existe
     */
    @Test
    void buscarUsuarioPorId_UsuarioNaoEncontrado() throws Exception {
        // Arrange - Preparar dados de teste
        when(usuarioService.buscarUsuarioPorId(999L)).thenReturn(Optional.empty());

        // Act & Assert - Executar e verificar
        mockMvc.perform(get("/api/usuarios/999"))
                .andExpect(status().isNotFound());
    }

    /**
     * Teste para verificar disponibilidade de username
     * Verifica se o endpoint GET /api/usuarios/username-disponivel/{username} funciona
     */
    @Test
    void verificarUsernameDisponivel_Sucesso() throws Exception {
        // Arrange - Preparar dados de teste
        when(usuarioService.usernameDisponivel("novo_username")).thenReturn(true);

        // Act & Assert - Executar e verificar
        mockMvc.perform(get("/api/usuarios/username-disponivel/novo_username"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(true));
    }
}
