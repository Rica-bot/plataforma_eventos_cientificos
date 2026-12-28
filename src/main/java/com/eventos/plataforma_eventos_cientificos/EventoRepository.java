package com.eventos.plataforma_eventos_cientificos;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;


public interface EventoRepository extends JpaRepository <Evento, Long>{

    
    @Query(value = "SELECT * FROM evento", nativeQuery= true)
    List<Evento> listar();

    @Modifying
    @Transactional
    @Query(value= "INSERT INTO Evento (titulo, quando, sitio)" + "VALUES (:titulo, :quando,:sitio)", nativeQuery = true)
    public void guardar(@Param("titulo") String titulo, @Param("quando") LocalDate quando, @Param("sitio") String sitio);


} 
