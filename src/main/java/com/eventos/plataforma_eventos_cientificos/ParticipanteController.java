package com.eventos.plataforma_eventos_cientificos;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// O controller é o q vai atendar os pedidos feitos  no site e devolve as respostas

@RestController
public class ParticipanteController {

    private final ParticipanteRepository repository;  // Aqui injectamos uma dependecia, para puder comunicar com o repositorio 

    public ParticipanteController(ParticipanteRepository repository) { // fez isso para o repository só receber dados aqui neste construtor
        this.repository = repository;
    }

    @GetMapping("/participantes")   // este mapping é só para mostrar os dados que tem na tabela 
    public List<Participante> listar() {
        return repository.listar();
    }

    @PostMapping("/participantes") // este mapping é para receber ou registrar os dados q serão dados no site
    public String Registrar(@RequestParam String nome,@RequestParam String email, @RequestParam String categoria) {
        repository.guardar(nome, email, categoria);
        return "Participante registado com sucesso!";
        
    }
    
}