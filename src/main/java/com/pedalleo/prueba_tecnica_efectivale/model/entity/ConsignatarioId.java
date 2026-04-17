package com.pedalleo.prueba_tecnica_efectivale.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ConsignatarioId implements Serializable {

    private Integer clienteId;

    private Integer consignatarioId;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ConsignatarioId that = (ConsignatarioId) o;
        return Objects.equals(clienteId, that.clienteId) && Objects.equals(consignatarioId, that.consignatarioId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clienteId, consignatarioId);
    }

}
