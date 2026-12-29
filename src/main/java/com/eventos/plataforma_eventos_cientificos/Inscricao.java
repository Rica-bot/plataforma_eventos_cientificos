package com.eventos.plataforma_eventos_cientificos;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Inscricao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  Long nmr_parti;
    private Long nmr_evento;

    protected Inscricao(){}

    public Inscricao( Long nmr_parti, Long nmr_evento){

        this.nmr_parti= nmr_parti;
        this.nmr_evento= nmr_evento;
    }

    public Long getId(){
        return id;
    }
    
    public Long getNmr_parti(){
        return nmr_parti;
    }

    public Long getNmr_evento(){
        return nmr_evento;
    } 

}
