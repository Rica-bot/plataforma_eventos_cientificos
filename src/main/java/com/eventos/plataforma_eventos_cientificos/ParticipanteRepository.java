package com.eventos.plataforma_eventos_cientificos;

//Repositorio é onde o programa comnunica com a base de dados//

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ParticipanteRepository extends JpaRepository<Participante, Long> {     // aqui criou-se um contrato de acesso ao banco de dados

    @Query(value = "SELECT * FROM participante", nativeQuery = true)      // este Query selecionou toda a tabela participante no sql
    List<Participante> listar();      // aqui ele vai mostrar a o conteudo dentro da tabela participante no sql

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO participante (nome, email, categoria) "       // aqui ele selecionou a tabela lá no sql
                 + "VALUES (:nome, :email, :categoria)", nativeQuery = true)
    void guardar(@Param("nome") String nome,
                 @Param("email") String email,
                 @Param("categoria") String categoria);     //aqui ele vai guardar o conteudo dentro da tabela
}
