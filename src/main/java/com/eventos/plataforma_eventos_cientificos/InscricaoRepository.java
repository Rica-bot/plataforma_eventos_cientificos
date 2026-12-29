package com.eventos.plataforma_eventos_cientificos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;


import java.util.List;

public interface InscricaoRepository extends JpaRepository <Inscricao, Long> {


    @Query( value = "SELECT * FROM inscricao", nativeQuery= true)
    List<Inscricao> listar();

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO Inscricao( nmr_parti, nmr_evento)"+"VALUES (:nmr_parti, :nmr_evento)", nativeQuery= true)
    void guardar(@Param("nmr_parti") Long nmr_parti, @Param("nmr_evento") Long nmr_evento);


}
