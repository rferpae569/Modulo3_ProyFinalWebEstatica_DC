package com.ProyectoFinalModulo3Parte2.UniversoDC.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UniversoDcController {

    @GetMapping("/")
    public String index() {
        // Busca src/main/resources/templates/index.html
        return "index";
    }

    @GetMapping("/heroes")
    public String heroes() {
        // Busca src/main/resources/templates/heroes.html
        return "heroes";
    }

    @GetMapping("/villanos")
    public String villanos() {
        // Busca src/main/resources/templates/villanos.html
        return "villanos";
    }
}
