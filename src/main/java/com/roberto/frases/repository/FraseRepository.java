package com.roberto.frases.repository;

import com.roberto.frases.model.Frase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

@Repository
public interface FraseRepository extends JpaRepository<Frase, Long> {

    @Query("SELECT f FROM Frase f WHERE f.fechaProgramada = :fecha")
    Optional<Frase> findFraseDelDia(@Param("fecha") LocalDate fecha);

    List<Frase> findByTextoContainingIgnoreCase(String texto);

    List<Frase> findByAutorId(Long autorId);

    List<Frase> findByCategoriaId(Long categoriaId);
}
