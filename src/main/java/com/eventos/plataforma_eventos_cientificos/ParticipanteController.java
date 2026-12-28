package com.eventos.plataforma_eventos_cientificos;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ParticipanteController {

    private final ParticipanteRepository repository;

    public ParticipanteController(ParticipanteRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/participantes")
    public List<Participante> listar() {
        return repository.listar();
    }

    @PostMapping("/participante")
    public String Registrar(@RequestParam String nome,@RequestParam String email, @RequestParam String categoria) {
        repository.guardar(nome, email, categoria);
        return "Participante registado com sucesso!";
        
    }
    
}