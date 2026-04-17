package com.pedalleo.prueba_tecnica_efectivale.model.dto.view;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class ClienteViewDto {

    private Integer clienteId;

    private String clienteNombre;

    private Boolean clienteActivo;

    private OffsetDateTime clienteFechaCreacion;

}
