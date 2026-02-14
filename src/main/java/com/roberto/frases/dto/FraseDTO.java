package com.roberto.frases.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FraseDTO {
    private Long id;

    @NotBlank(message = "El texto es obligatorio")
    private String texto;

    private LocalDate fechaProgramada;

    @NotNull(message = "El autor es obligatorio")
    private Long autorId;
    private String autorNombre;

    @NotNull(message = "La categoría es obligatoria")
    private Long categoriaId;
    private String categoriaNombre;

    private Long visualizaciones;
}
