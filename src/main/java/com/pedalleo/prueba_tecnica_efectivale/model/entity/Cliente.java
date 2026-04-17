package com.pedalleo.prueba_tecnica_efectivale.model.entity;

import lombok.*;

import javax.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "cliente")
// Lombok Annotations
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "clienteid")
    private Integer clienteId;

    @Column(name = "clienteactvio", nullable = false)
    private Boolean clienteActivo;

    @Column(name = "clientenombre", nullable = false)
    private String clienteNombre;

    @Column(name = "clientefechacreacion", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime clienteFechaCreacion;

    @Column(name = "clientefechamodificacion", nullable = false, insertable = false, updatable = false)
    private OffsetDateTime clienteFechaModificacion;
}
