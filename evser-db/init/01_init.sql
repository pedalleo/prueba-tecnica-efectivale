-- =========================================================
-- TABLAS
-- =========================================================

-- Cliente
CREATE TABLE IF NOT EXISTS cliente (
    clienteid serial,
    clienteactivo boolean NOT NULL,
    clientenombre varchar NOT NULL,
    clientefechacreacion timestamptz(3) NOT NULL DEFAULT now(),
    clientefechamodificacion timestamptz(3) NOT NULL DEFAULT now(),
    CONSTRAINT cliente_pkey PRIMARY KEY (clienteid)
);

-- Consignatario
CREATE TABLE IF NOT EXISTS consignatario (
    clienteid int4 NOT NULL,
    consignatarioid int4 NOT NULL,
    consignatarioactivo boolean NOT NULL,
    consignatarionombre varchar NOT NULL,
    consignatariofechacreacion timestamptz(3) NOT NULL DEFAULT now(),
    consignatariofechamodificacion timestamptz(3) NOT NULL DEFAULT now(),
    CONSTRAINT consignatario_pkey PRIMARY KEY (clienteid, consignatarioid),
    CONSTRAINT consignatario_clienteid_fk
        FOREIGN KEY (clienteid) REFERENCES cliente(clienteid)
);

-- =========================================================
-- FUNCTIONS PARA CONSULTAR
-- (más práctico en PostgreSQL para devolver tablas)
-- =========================================================

-- Cliente
CREATE OR REPLACE FUNCTION sp_get_clientes()
RETURNS TABLE (
    clienteid int,
    clienteactivo boolean,
    clientenombre varchar,
    clientefechacreacion timestamptz,
    clientefechamodificacion timestamptz
)
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
    SELECT
        c.clienteid,
        c.clienteactivo,
        c.clientenombre,
        c.clientefechacreacion,
        c.clientefechamodificacion
    FROM cliente c
    ORDER BY c.clientefechacreacion DESC
    LIMIT 5;
END;
$$;

-- Consignatario
CREATE OR REPLACE FUNCTION sp_get_consignatarios()
RETURNS TABLE (
    clienteid int,
    consignatarioid int,
    consignatarioactivo boolean,
    consignatarionombre varchar,
    consignatariofechacreacion timestamptz,
    consignatariofechamodificacion timestamptz
)
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
    SELECT
        c.clienteid,
        c.consignatarioid,
        c.consignatarioactivo,
        c.consignatarionombre,
        c.consignatariofechacreacion,
        c.consignatariofechamodificacion
    FROM consignatario c
    ORDER BY c.consignatariofechacreacion DESC
    LIMIT 5;
END;
$$;

-- =========================================================
-- PROCEDURES PARA AGREGAR
-- =========================================================

-- Cliente
CREATE OR REPLACE PROCEDURE sp_add_cliente(
    IN p_clientenombre varchar,
    IN p_clienteactivo boolean,
    INOUT p_clienteid int
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO cliente (
        clientenombre,
        clienteactivo
    )
    VALUES (
        p_clientenombre,
        p_clienteactivo
    )
    RETURNING cliente.clienteid INTO p_clienteid;
END;
$$;

-- Consignatario
CREATE OR REPLACE PROCEDURE sp_add_consignatario(
    IN p_clienteid int,
    IN p_consignatarionombre varchar,
    IN p_consignatarioactivo boolean,
    INOUT p_consignatarioid int
)
LANGUAGE plpgsql
AS $$
BEGIN
    SELECT COALESCE(MAX(consignatarioid), 0) + 1
    INTO p_consignatarioid
    FROM consignatario
    WHERE clienteid = p_clienteid;

    INSERT INTO consignatario (
        clienteid,
        consignatarioid,
        consignatarionombre,
        consignatarioactivo
    )
    VALUES (
        p_clienteid,
        p_consignatarioid,
        p_consignatarionombre,
        p_consignatarioactivo
    );
END;
$$;

-- =========================================================
-- PROCEDURES PARA ACTUALIZAR
-- =========================================================

-- Cliente
CREATE OR REPLACE PROCEDURE sp_update_cliente(
    IN p_clienteid int,
    IN p_clientenombre varchar,
    IN p_clienteactivo boolean
)
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE cliente
    SET
        clientenombre = p_clientenombre,
        clienteactivo = p_clienteactivo,
        clientefechamodificacion = now()
    WHERE clienteid = p_clienteid;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Cliente con ID % no encontrado', p_clienteid;
    END IF;
END;
$$;

-- Consignatario
CREATE OR REPLACE PROCEDURE sp_update_consignatario(
    IN p_clienteid int,
    IN p_consignatarioid int,
    IN p_consignatarionombre varchar,
    IN p_consignatarioactivo boolean
)
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE consignatario
    SET
        consignatarionombre = p_consignatarionombre,
        consignatarioactivo = p_consignatarioactivo,
        consignatariofechamodificacion = now()
    WHERE clienteid = p_clienteid
      AND consignatarioid = p_consignatarioid;

    IF NOT FOUND THEN
        RAISE EXCEPTION
            'Consignatario con ID % para cliente % no encontrado',
            p_consignatarioid, p_clienteid;
    END IF;
END;
$$;


-- =========================================================
-- PROCEDURES PARA REASIGNAR CONSIGNATARIO
-- =========================================================

CREATE OR REPLACE PROCEDURE sp_reassign_consignatario(
    IN p_clienteid_actual INT,
    IN p_consignatarioid_actual INT,
    IN p_clienteid_nuevo INT,
    IN p_consignatarionombre VARCHAR,
    IN p_consignatarioactivo BOOLEAN,
    INOUT p_consignatarioid_nuevo INT
)
LANGUAGE plpgsql
AS $$
BEGIN
    -- Validates original consignatario exists
    IF NOT EXISTS (
        SELECT 1
        FROM consignatario
        WHERE clienteid = p_clienteid_actual
          AND consignatarioid = p_consignatarioid_actual
    ) THEN
        RAISE EXCEPTION
            'Consignatario con ID % para cliente % no encontrado',
            p_consignatarioid_actual, p_clienteid_actual;
    END IF;

    -- Validates destination client exists
    IF NOT EXISTS (
        SELECT 1
        FROM cliente
        WHERE clienteid = p_clienteid_nuevo
    ) THEN
        RAISE EXCEPTION
            'Cliente destino con ID % no encontrado',
            p_clienteid_nuevo;
    END IF;

    -- If client does not change, keep same consignatarioid
    IF p_clienteid_actual = p_clienteid_nuevo THEN
        p_consignatarioid_nuevo := p_consignatarioid_actual;

UPDATE consignatario
SET consignatarionombre = p_consignatarionombre,
    consignatarioactivo = p_consignatarioactivo,
    consignatariofechamodificacion = now()
WHERE clienteid = p_clienteid_actual
  AND consignatarioid = p_consignatarioid_actual;

ELSE
        -- Generates next consignatarioid for destination client
SELECT COALESCE(MAX(consignatarioid), 0) + 1
INTO p_consignatarioid_nuevo
FROM consignatario
WHERE clienteid = p_clienteid_nuevo;

-- Moves consignatario to destination client
UPDATE consignatario
SET clienteid = p_clienteid_nuevo,
    consignatarioid = p_consignatarioid_nuevo,
    consignatarionombre = p_consignatarionombre,
    consignatarioactivo = p_consignatarioactivo,
    consignatariofechamodificacion = now()
WHERE clienteid = p_clienteid_actual
  AND consignatarioid = p_consignatarioid_actual;
END IF;
END;
$$;