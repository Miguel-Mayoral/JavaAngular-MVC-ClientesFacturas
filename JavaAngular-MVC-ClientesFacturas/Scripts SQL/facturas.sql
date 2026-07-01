-- Limpia objetos existentes para recrear el esquema
BEGIN
    -- Elimina la tabla de bitácora
    EXECUTE IMMEDIATE 'DROP TABLE FACTURAS_BIT CASCADE CONSTRAINTS ';
EXCEPTION
    WHEN OTHERS THEN NULL; -- Ignora errores
END;
/

BEGIN
    -- Elimina la secuencia de clientes
    EXECUTE IMMEDIATE 'DROP SEQUENCE SEQ_FACTURAS_ID';
EXCEPTION
    WHEN OTHERS THEN NULL; -- Ignora errores
END;
/

BEGIN
    -- Elimina la tabla de clientes
    EXECUTE IMMEDIATE 'DROP TABLE FACTURAS CASCADE CONSTRAINTS ';
EXCEPTION
    WHEN OTHERS THEN NULL; -- Ignora errores
END;
/

-- Tabla principal de facturas
CREATE TABLE FACTURAS (
    ID_FACTURA VARCHAR2(36) NOT NULL, -- ID único de la factura
    ID_CLIENTE VARCHAR2(36) NOT NULL, -- ID del cliente
    MONTO_TOTAL NUMBER(10,2) NOT NULL, -- Monto total de la factura
    FOLIO VARCHAR2(20) NOT NULL, -- Folio de la factura
    ANIO NUMBER(4) DEFAULT EXTRACT(YEAR FROM SYSDATE), -- Año de la factura
    FECHA_FACTURA DATE DEFAULT SYSDATE,
    ESTADO NUMBER(1) NOT NULL, -- Estado (1=Activo, 0=Inactivo)-- Fecha de emisión de la factura

    -- Llave primaria de la tabla
    CONSTRAINT pk_id_factura_facturas PRIMARY KEY (ID_FACTURA)
);

-- Documentación de la tabla y columnas
COMMENT ON TABLE FACTURAS IS 'Tabla que contiene la informacion de las facturas';
COMMENT ON COLUMN FACTURAS.ID_FACTURA IS 'Llave primaria de la tabla facturas';
COMMENT ON COLUMN FACTURAS.ID_CLIENTE IS 'ID del cliente asociado a la factura';
COMMENT ON COLUMN FACTURAS.MONTO_TOTAL IS 'Monto total de la factura';
COMMENT ON COLUMN FACTURAS.FOLIO IS 'Folio de la factura';
COMMENT ON COLUMN FACTURAS.ANIO IS 'Anio de la factura';
COMMENT ON COLUMN FACTURAS.FECHA_FACTURA IS 'Fecha de emision de la factura';
COMMENT ON COLUMN FACTURAS.ESTADO IS 'Bandera para borrado logico';

-- Secuencia para generar IDs consecutivos
CREATE SEQUENCE SEQ_FACTURAS_ID
START WITH 1
INCREMENT BY 1
MINVALUE 1
NOCACHE
NOCYCLE;

-- Genera automáticamente el ID de la factura
CREATE OR REPLACE TRIGGER TRG_FACTURA_ID
BEFORE INSERT ON FACTURAS
FOR EACH ROW
BEGIN
    IF :NEW.ID_FACTURA IS NULL THEN
        :NEW.ID_FACTURA := 'FAC-' || LPAD(SEQ_FACTURAS_ID.NEXTVAL, 6, '0');
    END IF;
END;
/

-- Tabla de bitácora de facturas
CREATE TABLE FACTURAS_BIT (
    ID_FACTURA_BIT VARCHAR2(36) NOT NULL, -- ID único de la bitácora
    ID_FACTURA VARCHAR2(36) NOT NULL, -- ID de la factura
    ID_CLIENTE VARCHAR2(36) NOT NULL, -- ID del cliente
    MONTO_TOTAL NUMBER(10,2) NOT NULL, -- Monto total de la factura
    FOLIO VARCHAR2(20) NOT NULL, -- Folio de la factura
    ANIO NUMBER(4) NOT NULL, -- Año de la factura
    FECHA_FACTURA DATE DEFAULT SYSDATE, -- Fecha de emisión de la factura
    ESTADO NUMBER(1) NOT NULL, -- Estado del cliente
    FECHA_CREACION DATE DEFAULT SYSDATE, -- Fecha de creación del movimiento
    FECHA_MODIFICACION DATE, -- Fecha de modificación
    ACCION VARCHAR2(10) NOT NULL, -- Acción realizada
    IP VARCHAR2(30) NOT NULL, -- IP origen de la operación

    -- Llave primaria de la bitácora
    CONSTRAINT pk_id_factura_bit_facturas_bit PRIMARY KEY (ID_FACTURA_BIT)
                          -- Llave foranea de la bitácora
  --  CONSTRAINT fk_clientes_bit_cliente FOREIGN KEY (ID_FACTURA) REFERENCES FACTURAS(ID_FACTURA)

);

-- Documentación de la tabla de bitácora
COMMENT ON TABLE FACTURAS_BIT IS 'Tabla de bitacora que contiene la informacion de las facturas';
COMMENT ON COLUMN FACTURAS_BIT.ID_FACTURA_BIT IS 'Llave primaria de la bitacora';
COMMENT ON COLUMN FACTURAS_BIT.ID_FACTURA IS 'ID de la factura';
COMMENT ON COLUMN FACTURAS_BIT.ID_CLIENTE IS 'ID del cliente';
COMMENT ON COLUMN FACTURAS_BIT.MONTO_TOTAL IS 'Monto total de la factura';
COMMENT ON COLUMN FACTURAS_BIT.FOLIO IS 'Folio de la factura';
COMMENT ON COLUMN FACTURAS_BIT.ANIO IS 'Anio de la factura';
COMMENT ON COLUMN FACTURAS_BIT.FECHA_FACTURA IS 'Fecha de emision de la factura';
COMMENT ON COLUMN FACTURAS_BIT.ESTADO IS 'Estado del cliente';
COMMENT ON COLUMN FACTURAS_BIT.FECHA_CREACION IS 'Fecha de creacion del registro';
COMMENT ON COLUMN FACTURAS_BIT.FECHA_MODIFICACION IS 'Fecha de modificacion del registro';
COMMENT ON COLUMN FACTURAS_BIT.ACCION IS 'Accion realizada';
COMMENT ON COLUMN FACTURAS_BIT.IP IS 'IP origen de la operacion';


-- Registra en bitácora las inserciones y modificaciones de facturas
CREATE OR REPLACE TRIGGER TRG_FACTURAS_AUD
AFTER INSERT OR UPDATE ON FACTURAS
FOR EACH ROW
DECLARE
    -- Tipo de operación realizada
    V_ACCION VARCHAR2(20);

    -- Fecha de creación registrada en bitácora
    V_FECHA_CREACION DATE := NULL;

    -- Fecha de modificación registrada en bitácora
    V_FECHA_MODIFICACION DATE := NULL;

BEGIN
    -- Factura creada
    IF INSERTING THEN
        V_ACCION := 'INSERT';
        V_FECHA_CREACION := SYSDATE;

    -- Factura modificada
    ELSIF UPDATING THEN
        V_FECHA_MODIFICACION := SYSDATE;
        V_FECHA_CREACION := :OLD.FECHA_FACTURA;

        -- Factura desactivado
        IF :OLD.ESTADO = 1 AND :NEW.ESTADO = 0 THEN
            V_ACCION := 'DACTIVE';

        -- Factura activado
        ELSIF :OLD.ESTADO = 0 AND :NEW.ESTADO = 1 THEN
            V_ACCION := 'ACTIVE';

        -- Actualización general
        ELSE
            V_ACCION := 'UPDATE';
        END IF;
    END IF;

    -- Inserta el movimiento en la bitácora
    INSERT INTO FACTURAS_BIT (
        ID_FACTURA_BIT,
        ID_FACTURA,
        ID_CLIENTE,
        MONTO_TOTAL,
        FOLIO,
        ANIO,
        FECHA_FACTURA,
        ESTADO,
        FECHA_CREACION,
        FECHA_MODIFICACION,
        ACCION,
        IP
    )
    VALUES (
        SYS_GUID(),          -- ID único de bitácora
        :NEW.ID_FACTURA,
        :NEW.ID_CLIENTE,
        :NEW.MONTO_TOTAL,
        :NEW.FOLIO,
        :NEW.ANIO,
        :NEW.FECHA_FACTURA,
        :NEW.ESTADO,
        V_FECHA_CREACION,
        V_FECHA_MODIFICACION,
        V_ACCION,
        FN_GET_IP            -- IP de origen
    );
END;
/

-- Obtiene la IP o nombre del host de la conexión
CREATE OR REPLACE FUNCTION FN_GET_IP
RETURN VARCHAR2
IS
BEGIN
    -- Obtiene IP o host de la sesión actual
    RETURN NVL(
        SYS_CONTEXT('USERENV','IP_ADDRESS'),
        SYS_CONTEXT('USERENV','HOST')
    );

EXCEPTION
    -- Retorna valor por defecto si ocurre un error
    WHEN OTHERS THEN
        RETURN 'LOCALHOST';
END FN_GET_IP;
/

-- Datos de prueba
INSERT INTO FACTURAS (ID_CLIENTE, MONTO_TOTAL, FOLIO, ANIO, FECHA_FACTURA, ESTADO)
VALUES ('CLI-000001', 1500.50, 'FAC-2026-001', 2000, TO_DATE('01/06/2026','DD/MM/YYYY'),1);

INSERT INTO FACTURAS (ID_CLIENTE, MONTO_TOTAL, FOLIO, ANIO, FECHA_FACTURA, ESTADO)
VALUES ('CLI-000002', 3200.00, 'FAC-2026-002', 2015, TO_DATE('02/06/2026','DD/MM/YYYY'),1);

INSERT INTO FACTURAS (ID_CLIENTE, MONTO_TOTAL, FOLIO, ANIO, FECHA_FACTURA, ESTADO)
VALUES ('CLI-000003', 875.75, 'FAC-2026-003', 2020, TO_DATE('03/06/2026','DD/MM/YYYY'),1);

INSERT INTO FACTURAS (ID_CLIENTE, MONTO_TOTAL, FOLIO, ANIO, FECHA_FACTURA, ESTADO)
VALUES ('CLI-000004', 4500.25, 'FAC-2026-004', 2023, TO_DATE('04/06/2026','DD/MM/YYYY'),1);

INSERT INTO FACTURAS (ID_CLIENTE, MONTO_TOTAL, FOLIO, FECHA_FACTURA, ESTADO)
VALUES ('CLI-000005', 999.99, 'FAC-2026-005', TO_DATE('05/06/2026','DD/MM/YYYY'),0);
commit; --pa que no se queden los cambios en memoria


-- Consulta de clientes
 SELECT * FROM FACTURAS;
--
-- -- Desactiva un cliente
-- UPDATE FACTURAS
-- SET MONTO_TOTAL = 2000
-- WHERE ID_CLIENTE = 'CLI-000004';
--
-- -- Consulta de bitácora
-- SELECT * FROM FACTURAS_BIT;