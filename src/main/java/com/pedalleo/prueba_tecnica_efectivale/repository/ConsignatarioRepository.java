package com.pedalleo.prueba_tecnica_efectivale.repository;

import com.pedalleo.prueba_tecnica_efectivale.model.entity.Consignatario;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class ConsignatarioRepository {

    @PersistenceContext
    private EntityManager entityManager;

    // Calls POstgreSQL function and maps return value to Consignatario entity
    public List<Consignatario> findLast5Consignatarios() {

        String sql = "SELECT * FROM sp_get_consignatarios()";

        return entityManager
                .createNativeQuery(sql, Consignatario.class)
                .getResultList();
    }

    // Calls stored procedure (SP), inserts new consignee and returns id from consignee added
    @Transactional
    public Integer addConsignatario(Integer clienteId, String consignatarioNombre, Boolean consignatarioActivo) {

        StoredProcedureQuery query = entityManager
                .createStoredProcedureQuery("sp_add_consignatario");

        query.registerStoredProcedureParameter("p_clienteid", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_consignatarionombre", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_consignatarioactivo", Boolean.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_consignatarioid", Integer.class, ParameterMode.INOUT);

        query.setParameter("p_clienteid", clienteId);
        query.setParameter("p_consignatarionombre", consignatarioNombre);
        query.setParameter("p_consignatarioactivo", consignatarioActivo);
        query.setParameter("p_consignatarioid", null);

        query.execute();

        return (Integer) query.getOutputParameterValue("p_consignatarioid");
    }

    // Calls stored procedure (SP) to update an existing consignee
    @Transactional
    public void updateConsignatario(Integer clienteId,
                                Integer consignatarioId,
                                String consignatarioNombre,
                                Boolean consignatarioActivo) {

        StoredProcedureQuery query = entityManager
                .createStoredProcedureQuery("sp_update_consignatario");

        query.registerStoredProcedureParameter("p_clienteid", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_consignatarioid", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_consignatarionombre", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_consignatarioactivo", Boolean.class, ParameterMode.IN);

        query.setParameter("p_clienteid", clienteId);
        query.setParameter("p_consignatarioid", consignatarioId);
        query.setParameter("p_consignatarionombre", consignatarioNombre);
        query.setParameter("p_consignatarioactivo", consignatarioActivo);

        query.execute();
    }

}
