package com.eventos.plataforma_eventos_cientificos;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;






@RestController
public class InscricaoController {

    private final InscricaoRepository repository;

    public InscricaoController(InscricaoRepository repository){
        this.repository= repository;
    }

    @GetMapping("/inscricao")
    public List<Inscricao> listar(){
        return repository.listar();
    }

    @PostMapping("/inscricao")
    public String Registrar(@RequestParam Long nmr_parti, @RequestParam Long nmr_evento) {
        repository.guardar(nmr_parti, nmr_evento);
        return "Inscrição feita com sucesso!";
    }
}
