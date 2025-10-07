package com.unipar.microblog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação Microblog Jefferson
 * Projeto desenvolvido para a Unipar - Universidade Paranaense
 * 
 * Esta classe inicia a aplicação Spring Boot e configura o contexto da aplicação
 */
@SpringBootApplication
public class MicroblogJeffersonApplication {

    public static void main(String[] args) {
        // Inicia a aplicação Spring Boot
        SpringApplication.run(MicroblogJeffersonApplication.class, args);
    }
}

