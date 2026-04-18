package com.pedalleo.prueba_tecnica_efectivale.model.dto.request;

import lombok.Data;

import javax.validation.constraints.*;

@Data
public class ConsignatarioRequestDto {

    // Validation using annotations
    @NotNull(message = "El ID del cliente es obligatorio.")
    @Positive(message = "El ID del cliente debe ser mayor a cero.")
    private Integer clienteId;

    @NotBlank(message = "El nombre del consignatario es obligatorio.")
    @Size(min = 2, max = 255, message = "El nombre del consignatario debe estar entre {min} y {max} caracteres.")
    @Pattern(
            regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$",
            message = "El nombre del consignatario no debe contener números ni caracteres especiales."
    )
    private String consignatarioNombre;

    @NotNull(message = "Debe indicar si el consignatario está activo.")
    private Boolean consignatarioActivo;

}
