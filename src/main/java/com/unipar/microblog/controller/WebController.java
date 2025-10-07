package com.unipar.microblog.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller para páginas web
 * Projeto Unipar - Jefferson
 * 
 * Este controller serve as páginas HTML da interface web
 */
@Controller
public class WebController {
    
    /**
     * Serve a página inicial do microblog
     * @return nome da página HTML
     */
    @GetMapping("/")
    public String home() {
        return "index.html";
    }
    
    /**
     * Serve a página inicial (alternativa)
     * @return nome da página HTML
     */
    @GetMapping("/home")
    public String homePage() {
        return "index.html";
    }
}


