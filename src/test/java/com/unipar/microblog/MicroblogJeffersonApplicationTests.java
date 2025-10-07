package com.unipar.microblog;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Testes básicos para a aplicação Microblog Jefferson
 * Projeto Unipar - Jefferson
 * 
 * Esta classe contém testes básicos para verificar se a aplicação
 * está configurada corretamente e consegue inicializar
 */
@SpringBootTest
@ActiveProfiles("test")
class MicroblogJeffersonApplicationTests {

    /**
     * Teste básico para verificar se o contexto da aplicação carrega corretamente
     * Este teste verifica se todas as configurações estão corretas
     */
    @Test
    void contextLoads() {
        // Este teste verifica se o contexto Spring Boot carrega sem erros
        // Se houver problemas de configuração, este teste falhará
    }

    /**
     * Teste para verificar se a aplicação principal pode ser executada
     * Este teste garante que a classe principal está configurada corretamente
     */
    @Test
    void applicationStarts() {
        // Este teste verifica se a aplicação pode ser iniciada
        // Sem problemas de configuração ou dependências
    }
}


