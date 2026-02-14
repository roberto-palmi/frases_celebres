package com.roberto.frases.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "frases")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Frase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El texto de la frase es obligatorio")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String texto;

    @Column(name = "fecha_programada")
    private LocalDate fechaProgramada;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "autor_id")
    private Autor autor;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    // Extension: Contador de visualizaciones
    @Column(nullable = false)
    private Long visualizaciones = 0L;
}
