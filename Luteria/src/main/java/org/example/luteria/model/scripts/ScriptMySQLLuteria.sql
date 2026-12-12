CREATE DATABASE IF NOT EXISTS luteria
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_spanish_ci;

USE luteria;

DROP TABLE IF EXISTS INSTRUMENTO;
DROP TABLE IF EXISTS ID_TIPO;
DROP TABLE IF EXISTS CLIENTE;

CREATE TABLE CLIENTE
(
    rut_cli    VARCHAR(13)  NOT NULL,
    nom_cli    VARCHAR(100) NOT NULL,
    tel_cli    VARCHAR(15)  NOT NULL,
    correo_cli VARCHAR(100) NOT NULL,
    dir_cli    VARCHAR(100) NOT NULL
);

ALTER TABLE CLIENTE
    ADD CONSTRAINT CLIENTE_PK PRIMARY KEY (rut_cli);

CREATE TABLE ID_TIPO
(
    id_tipo          TINYINT     NOT NULL,
    descripcion_tipo VARCHAR(30) NOT NULL
);

ALTER TABLE ID_TIPO
    ADD CONSTRAINT ID_TIPO_PK PRIMARY KEY (id_tipo);

CREATE TABLE INSTRUMENTO
(
    CLIENTE_rut_cli      VARCHAR(13)  NOT NULL,
    cod_ins              VARCHAR(30)  NOT NULL,
    nom_ins              VARCHAR(100) NOT NULL,
    marca_ins            VARCHAR(100) NOT NULL,
    anio_fab_ins         SMALLINT     NOT NULL,
    deterioro_ins        TINYINT      NOT NULL,
    estado_ins           VARCHAR(30)  NOT NULL,
    tipo_ins             TINYINT      NOT NULL,
    fec_ingreso_ins      DATE         NOT NULL,
    encordado_cuerda_ins VARCHAR(30)     NULL,
    num_cuerdas_ins      TINYINT      NULL,
    tipo_parche_ins      VARCHAR(30)      NULL,
    diam_perc_ins        TINYINT      NULL,
    siste_llave_ins      VARCHAR(30)     NULL,
    num_llave_ins        TINYINT      NULL,

    CONSTRAINT INSTRUMENTO_DETERIORO_CK CHECK (deterioro_ins BETWEEN 1 AND 5),
    CONSTRAINT INSTRUMENTO_ANIO_CK      CHECK (anio_fab_ins BETWEEN 1700 AND 2026)
);

ALTER TABLE INSTRUMENTO
    ADD CONSTRAINT INSTRUMENTO_PK PRIMARY KEY (cod_ins);

ALTER TABLE INSTRUMENTO
    ADD CONSTRAINT INSTRUMENTO_TIPO_FK FOREIGN KEY (tipo_ins)
        REFERENCES ID_TIPO (id_tipo);

ALTER TABLE INSTRUMENTO
    ADD CONSTRAINT INSTRUMENTO_CLIENTE_FK FOREIGN KEY (CLIENTE_rut_cli)
        REFERENCES CLIENTE (rut_cli);

INSERT INTO ID_TIPO (id_tipo, descripcion_tipo)
VALUES (1, 'Cuerda'),
       (2, 'Viento'),
       (3, 'Percusión');

DROP TRIGGER IF EXISTS FKNTO_INSTRUMENTO;

DELIMITER //

CREATE TRIGGER FKNTO_INSTRUMENTO
    BEFORE UPDATE ON INSTRUMENTO
    FOR EACH ROW
BEGIN
    IF OLD.CLIENTE_rut_cli IS NOT NULL AND NEW.CLIENTE_rut_cli <> OLD.CLIENTE_rut_cli THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'No se puede transferir un instrumento a otro cliente';
    END IF;
END //

DELIMITER ;



-- Inserts
