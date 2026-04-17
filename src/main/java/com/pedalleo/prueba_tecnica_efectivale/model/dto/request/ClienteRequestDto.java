package com.pedalleo.prueba_tecnica_efectivale.model.dto.request;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Data
public class ClienteRequestDto {

    // Validation using annotations
    @NotBlank(message = "El nombre del cliente es obligatorio.")
    @Size(min = 2, max = 255, message ="El nombre del cliente debe estar entre {min} y {max} carácteres.")
    private String clienteNombre;

    @NotNull(message = "Debe de indicar si el cliente está activo.")
    private Boolean clienteActivo;

}
