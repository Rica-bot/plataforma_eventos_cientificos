package com.eventos.plataforma_eventos_cientificos;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// entidade ou molde do evento, com as suas respectivas variaveis

@Entity
public class Evento {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private LocalDate quando;
    private String sitio;

    protected Evento(){}

    public Evento(String titulo, LocalDate quando, String sitio){

        this.titulo=titulo;
        this.quando=quando;
        this.sitio=sitio;
    }

    public String getTitulo(){
        return titulo;
    }

    public LocalDate getQuando(){
        return quando;
    }

    public String getSitio(){
        return sitio;
    }
    
}
