package com.eventos.plataforma_eventos_cientificos;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Plataforma de eventos a funcionar!";
    }
}
