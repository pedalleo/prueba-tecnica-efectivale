package com.pedalleo.prueba_tecnica_efectivale.model.dto.view;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class ConsignatarioViewDto {

    private Integer clienteId;

    private Integer consignatarioId;

    private String consignatarioNombre;

    private Boolean consignatarioActivo;

    private OffsetDateTime consignatarioFechaCreacion;

}
