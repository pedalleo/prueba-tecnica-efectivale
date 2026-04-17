package com.pedalleo.prueba_tecnica_efectivale.model.entity;

import lombok.*;

import javax.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "consignatario")
@IdClass(ConsignatarioId.class)
// Lombok Annotations
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Consignatario {

    @Id
    @Column(name = "clienteid")
    private Integer clienteId;

    @Id
    @Column(name = "consignatarioid")
    private Integer consignatarioId;

    @Column(name = "consignatarioactivo", nullable = false)
    private Boolean consignatarioActivo;

    @Column(name = "consignatarionombre",  nullable = false)
    private String consignatarioNombre;

    @Column(name = "consignatariofechacreacion", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime consignatarioFechaCreacion;

    @Column(name = "consignatariofechamodificacion",  nullable = false, insertable = false, updatable = false)
    private OffsetDateTime consignatarioFechaModificacion;

}
