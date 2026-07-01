-- Limpia objetos existentes para recrear el esquema
BEGIN
    -- Elimina la tabla de bitácora
    EXECUTE IMMEDIATE 'DROP TABLE CLIENTES_BIT CASCADE CONSTRAINTS ';
EXCEPTION
    WHEN OTHERS THEN NULL; -- Ignora errores
END;
/

BEGIN
    -- Elimina la secuencia de clientes
    EXECUTE IMMEDIATE 'DROP SEQUENCE SEQ_CLIENTE_ID';
EXCEPTION
    WHEN OTHERS THEN NULL; -- Ignora errores
END;
/

BEGIN
    -- Elimina la tabla de clientes
    EXECUTE IMMEDIATE 'DROP TABLE CLIENTES CASCADE CONSTRAINTS ';
EXCEPTION
    WHEN OTHERS THEN NULL; -- Ignora errores
END;
/

-- Tabla principal de clientes
CREATE TABLE CLIENTES (
    ID_CLIENTE VARCHAR2(36) NOT NULL, -- ID único del cliente
    NOMBRE VARCHAR2(40) NOT NULL, -- Nombre del cliente
    APATERNO VARCHAR2(40) NOT NULL, -- Apellido paterno
    AMATERNO VARCHAR2(40), -- Apellido materno
    EMAIL VARCHAR2(100), -- Correo electrónico
    FECHA_ALTA DATE DEFAULT SYSDATE, -- Fecha de creación del registro
    ESTADO NUMBER(1) NOT NULL, -- Estado (1=Activo, 0=Inactivo)

    -- Llave primaria de la tabla
    CONSTRAINT pk_id_cliente_clientes PRIMARY KEY (ID_CLIENTE)
);

-- Documentación de la tabla y columnas
COMMENT ON TABLE CLIENTES IS 'Tabla que contiene la informacion del cliente';
COMMENT ON COLUMN CLIENTES.ID_CLIENTE IS 'LLave primaria de la tabla cliente';
COMMENT ON COLUMN CLIENTES.NOMBRE IS 'Nombre del cliente';
COMMENT ON COLUMN CLIENTES.APATERNO IS 'Apellido paterno del cliente';
COMMENT ON COLUMN CLIENTES.AMATERNO IS 'Apellido materno del cliente';
COMMENT ON COLUMN CLIENTES.EMAIL IS 'Correo del cliente';
COMMENT ON COLUMN CLIENTES.FECHA_ALTA IS 'Fecha de alta del cliente';
COMMENT ON COLUMN CLIENTES.ESTADO IS 'Bandera para borrado logico';

-- Secuencia para generar IDs consecutivos
CREATE SEQUENCE SEQ_CLIENTE_ID
START WITH 1
INCREMENT BY 1
MINVALUE 1
NOCACHE
NOCYCLE;

-- Genera automáticamente el ID del cliente
CREATE OR REPLACE TRIGGER TRG_CLIENTE_ID
BEFORE INSERT ON CLIENTES
FOR EACH ROW
BEGIN
    IF :NEW.ID_CLIENTE IS NULL THEN
        :NEW.ID_CLIENTE := 'CLI-' || LPAD(SEQ_CLIENTE_ID.NEXTVAL, 6, '0');
    END IF;
END;
/

-- Tabla de bitácora de clientes
CREATE TABLE CLIENTES_BIT (
    ID_CLIENTE_BIT  VARCHAR2(36)NOT NULL, -- ID único de la bitácora
    ID_CLIENTE VARCHAR2(36) NOT NULL, -- ID del cliente
    NOMBRE VARCHAR2(40) NOT NULL, -- Nombre del cliente
    APATERNO VARCHAR2(40) NOT NULL, -- Apellido paterno
    AMATERNO VARCHAR2(40), -- Apellido materno
    EMAIL VARCHAR2(100), -- Correo electrónico
    FECHA_ALTA DATE DEFAULT SYSDATE, -- Fecha de alta del cliente
    ESTADO NUMBER(1) NOT NULL, -- Estado del cliente
    FECHA_CREACION DATE DEFAULT SYSDATE, -- Fecha de creación del movimiento
    FECHA_MODIFICACION DATE, -- Fecha de modificación
    ACCION VARCHAR2(10) NOT NULL, -- Acción realizada
    IP VARCHAR2(30) NOT NULL, -- IP origen de la operación

    -- Llave primaria de la bitácora
    CONSTRAINT pk_id_cliente_bit_clientes_bit PRIMARY KEY (ID_CLIENTE_BIT),

    -- Llave foranea de la bitácora
    CONSTRAINT fk_clientes_bit_cliente FOREIGN KEY (ID_CLIENTE) REFERENCES CLIENTES(ID_CLIENTE)
);
-- Documentación de la tabla de bitácora
COMMENT ON TABLE CLIENTES_BIT IS 'Tabla de bitacora que contiene la informacion del cliente';
COMMENT ON COLUMN CLIENTES_BIT.ID_CLIENTE_BIT IS 'Llave primaria de la bitacora';
COMMENT ON COLUMN CLIENTES_BIT.ID_CLIENTE IS 'ID del cliente';
COMMENT ON COLUMN CLIENTES_BIT.NOMBRE IS 'Nombre del cliente';
COMMENT ON COLUMN CLIENTES_BIT.APATERNO IS 'Apellido paterno del cliente';
COMMENT ON COLUMN CLIENTES_BIT.AMATERNO IS 'Apellido materno del cliente';
COMMENT ON COLUMN CLIENTES_BIT.EMAIL IS 'Correo del cliente';
COMMENT ON COLUMN CLIENTES_BIT.FECHA_ALTA IS 'Fecha de alta del cliente';
COMMENT ON COLUMN CLIENTES_BIT.ESTADO IS 'Estado del cliente';
COMMENT ON COLUMN CLIENTES_BIT.FECHA_CREACION IS 'Fecha de creacion del registro';
COMMENT ON COLUMN CLIENTES_BIT.FECHA_MODIFICACION IS 'Fecha de modificacion del registro';
COMMENT ON COLUMN CLIENTES_BIT.ACCION IS 'Accion realizada';
COMMENT ON COLUMN CLIENTES_BIT.IP IS 'IP origen de la operacion';


-- Registra en bitácora las inserciones y modificaciones de clientes
CREATE OR REPLACE TRIGGER TRG_CLIENTES_AUD
AFTER INSERT OR UPDATE ON CLIENTES
FOR EACH ROW
DECLARE
    -- Tipo de operación realizada
    V_ACCION VARCHAR2(20);

    -- Fecha de creación registrada en bitácora
    V_FECHA_CREACION DATE := NULL;

    -- Fecha de modificación registrada en bitácora
    V_FECHA_MODIFICACION DATE := NULL;

BEGIN
    -- Registro creado
    IF INSERTING THEN
        V_ACCION := 'INSERT';
        V_FECHA_CREACION := SYSDATE;

    -- Registro modificado
    ELSIF UPDATING THEN
        V_FECHA_MODIFICACION := SYSDATE;
        V_FECHA_CREACION := :OLD.FECHA_ALTA;

        -- Cliente desactivado
        IF :OLD.ESTADO = 1 AND :NEW.ESTADO = 0 THEN
            V_ACCION := 'DACTIVE';

        -- Cliente activado
        ELSIF :OLD.ESTADO = 0 AND :NEW.ESTADO = 1 THEN
            V_ACCION := 'ACTIVE';

        -- Actualización general
        ELSE
            V_ACCION := 'UPDATE';
        END IF;
    END IF;

    -- Inserta el movimiento en la bitácora
    INSERT INTO CLIENTES_BIT (
        ID_CLIENTE_BIT,
        ID_CLIENTE,
        NOMBRE,
        APATERNO,
        AMATERNO,
        EMAIL,
        FECHA_ALTA,
        ESTADO,
        FECHA_CREACION,
        FECHA_MODIFICACION,
        ACCION,
        IP
    )
    VALUES (
        SYS_GUID(),          -- ID único de bitácora
        :NEW.ID_CLIENTE,
        :NEW.NOMBRE,
        :NEW.APATERNO,
        :NEW.AMATERNO,
        :NEW.EMAIL,
        :NEW.FECHA_ALTA,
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
INSERT INTO CLIENTES (NOMBRE, APATERNO, AMATERNO, EMAIL, ESTADO)
VALUES ('Juan','Perez','Lopez','juan.perez@mail.com',1);

INSERT INTO CLIENTES (NOMBRE, APATERNO, AMATERNO, EMAIL, ESTADO)
VALUES ('Maria','Gomez','Hernandez','maria.gomez@mail.com',1);

INSERT INTO CLIENTES (NOMBRE, APATERNO, AMATERNO, EMAIL, ESTADO)
VALUES ('Carlos','Ramirez',NULL,'carlos.ramirez@mail.com',1);

INSERT INTO CLIENTES (NOMBRE, APATERNO, AMATERNO, EMAIL, ESTADO)
VALUES ('Ana','Torres','Sanchez','ana.torres@mail.com',1);

INSERT INTO CLIENTES (NOMBRE, APATERNO, AMATERNO, EMAIL, ESTADO)
VALUES ('Luis','Martinez','Diaz','luis.martinez@mail.com',0);
commit; --pa que no se queden los cambios en memoria

-- -- Consulta de clientes
 SELECT * FROM CLIENTES;
--
-- -- Desactiva un cliente
-- UPDATE CLIENTES
-- SET ESTADO = 0
-- WHERE ID_CLIENTE = 'CLI-000001';
--
-- -- Consulta de bitácora
-- SELECT * FROM CLIENTES_BIT;