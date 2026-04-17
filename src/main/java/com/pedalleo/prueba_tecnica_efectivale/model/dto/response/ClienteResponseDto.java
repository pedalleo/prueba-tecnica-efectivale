package com.pedalleo.prueba_tecnica_efectivale.model.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClienteResponseDto {

    private Integer clienteId;

    private String clienteNombre;

    private Boolean clienteActivo;

}
