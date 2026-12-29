package com.eventos.plataforma_eventos_cientificos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// é um modelo ou entidade dos participantes cm as variaveis que ele vai tem
@Entity
public class Participante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String categoria;

    protected Participante() { }

    public Participante(String nome, String email, String categoria) {
        this.nome = nome;
        this.email = email;
        this.categoria = categoria;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getCategoria() { return categoria; }
}