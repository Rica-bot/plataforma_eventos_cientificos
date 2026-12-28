package com.eventos.plataforma_eventos_cientificos;

import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class EventoController {

    private final EventoRepository repository;

    public EventoController(EventoRepository repository){
        this.repository= repository;
    }

    @GetMapping("eventos")
    public List<Evento> listar(){
        return repository.listar();
    }

    @PostMapping("/evento")
    public String Registrar(@RequestParam String titulo,@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate quando, @RequestParam String sitio) {
        repository.guardar(titulo, quando, sitio);
        return "Participante registado com sucesso!";
        
    }
    

}
