package com.pedalleo.prueba_tecnica_efectivale.model.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConsignatarioResponseDto {

    private Integer clienteId;

    private Integer consignatarioId;

    private String consignatarioNombre;

    private Boolean consignatarioActivo;

}
