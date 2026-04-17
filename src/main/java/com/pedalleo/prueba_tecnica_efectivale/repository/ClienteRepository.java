package com.pedalleo.prueba_tecnica_efectivale.repository;

import com.pedalleo.prueba_tecnica_efectivale.model.entity.Cliente;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class ClienteRepository {

    @PersistenceContext
    private EntityManager entityManager;

    // Calls PostgreSQL function and maps return value to Cliente entity
    public List<Cliente> findLast5Clientes() {

        String sql = "SELECT * FROM sp_get_clientes()";

        return entityManager
                .createNativeQuery(sql, Cliente.class)
                .getResultList();
    }

    // Calls stored procedure (SP), inserts new client and returns id from added client
    @Transactional
    public Integer addCliente(String clienteNombre, Boolean clienteActivo) {

        StoredProcedureQuery query = entityManager
                .createStoredProcedureQuery("sp_add_cliente");

        query.registerStoredProcedureParameter("p_clientenombre", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_clienteactivo", Boolean.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_clienteid", Integer.class, ParameterMode.INOUT);

        query.setParameter("p_clientenombre", clienteNombre);
        query.setParameter("p_clienteactivo", clienteActivo);
        query.setParameter("p_clienteid", null);

        query.execute();

        return (Integer) query.getOutputParameterValue("p_clienteid");
    }

    // Calls stored procedure to update an existing client
    @Transactional
    public void updateCliente(Integer clienteId,
                             String clienteNombre,
                             Boolean clienteActivo) {

        StoredProcedureQuery query = entityManager
                .createStoredProcedureQuery("sp_update_cliente");

        query.registerStoredProcedureParameter("p_clienteid", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_clientenombre", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_clienteactivo", Boolean.class, ParameterMode.IN);

        query.setParameter("p_clienteid", clienteId);
        query.setParameter("p_clientenombre", clienteNombre);
        query.setParameter("p_clienteactivo", clienteActivo);

        query.execute();
    }

}
