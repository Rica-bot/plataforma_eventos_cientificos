package com.eventos.plataforma_eventos_cientificos;

import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

//este é o controlador do evento


@RestController
public class EventoController {

    private final EventoRepository repository; // fizemos novamente uma injecção de dependencia

    public EventoController(EventoRepository repository){  // só recebe dados com o construtor
        this.repository= repository;
    }

    @GetMapping("eventos")  // mapping que mostra os dados na tabela evento
    public List<Evento> listar(){
        return repository.listar();
    }

    @PostMapping("/eventos")  // mapping que recebe dados no site 
    public String Registrar(@RequestParam String titulo,@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate quando, @RequestParam String sitio) {
        repository.guardar(titulo, quando, sitio);
        return "Evento registado com sucesso!";
        
    }
    

}
