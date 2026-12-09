

CREATE TABLE INSTRUMENTO
(
    CLIENTE_rut_cli      VARCHAR (13)  NOT NULL ,
    cod_ins              VARCHAR (30)  NOT NULL ,
    nom_ins              VARCHAR (30)  NOT NULL ,
    marca_ins            VARCHAR (30)  NOT NULL ,
    anio_fab_ins         SMALLINT      NOT NULL ,
    deterioro_ins        TINYINT       NOT NULL ,
    estado_ins           VARCHAR (30)  NOT NULL ,
    tipo_ins             TINYINT       NOT NULL ,
    fec_ingreso_ins      DATETIME      NOT NULL ,
    encordado_cuerda_ins TINYINT ,
    num_cuerdas_ins      TINYINT ,
    tipo_parche_ins      TINYINT ,
    diam_perc_ins        TINYINT ,
    siste_llave_ins      TINYINT ,
    num_llave_ins        TINYINT
);

ALTER TABLE INSTRUMENTO
    ADD PRIMARY KEY ( cod_ins );

ALTER TABLE INSTRUMENTO
    ADD CONSTRAINT INSTRUMENTO_CLIENTE_FK FOREIGN KEY ( CLIENTE_rut_cli )
        REFERENCES CLIENTE ( rut_cli );

DROP TRIGGER IF EXISTS FKNTO_INSTRUMENTO;

DELIMITER //

CREATE TRIGGER FKNTO_INSTRUMENTO
    BEFORE UPDATE ON INSTRUMENTO
    FOR EACH ROW
BEGIN
    IF OLD.CLIENTE_rut_cli IS NOT NULL AND NEW.CLIENTE_rut_cli <> OLD.CLIENTE_rut_cli THEN
        SIGNAL SQLSTATE '45225'
        SET MESSAGE_TEXT = 'Non Transferable FK constraint INSTRUMENTO_CLIENTE_FK on table INSTRUMENTO is violated';
END IF;
END;
//

DELIMITER ;