-- Generado por Oracle SQL Developer Data Modeler 24.3.1.351.0831
--   en:        2026-12-09 19:26:30 CLST
--   sitio:      Oracle Database 21c
--   tipo:      Oracle Database 21c



-- predefined type, no DDL - MDSYS.SDO_GEOMETRY

-- predefined type, no DDL - XMLTYPE

CREATE TABLE CLIENTE
(
    rut_cli    VARCHAR2 (13)  NOT NULL ,
    nom_cli    VARCHAR2 (30)  NOT NULL ,
    tel_cli    NUMBER (9)  NOT NULL ,
    correo_cli VARCHAR2 (30)  NOT NULL ,
    dir_cli    VARCHAR2 (50)  NOT NULL
)
;

ALTER TABLE CLIENTE
    ADD CONSTRAINT CLIENTE_PK PRIMARY KEY ( rut_cli ) ;

CREATE TABLE ID_TIPO
(
    id_tipo             NUMBER (2)  NOT NULL ,
    descripcion_tipo    VARCHAR2 (30)  NOT NULL ,
    INSTRUMENTO_cod_ins VARCHAR2 (30)  NOT NULL
)
;

ALTER TABLE ID_TIPO
    ADD CONSTRAINT ID_TIPO_PK PRIMARY KEY ( id_tipo ) ;

CREATE TABLE INSTRUMENTO
(
    CLIENTE_rut_cli      VARCHAR2 (13) ,
    cod_ins              VARCHAR2 (30)  NOT NULL ,
    nom_ins              VARCHAR2 (30)  NOT NULL ,
    marca_ins            VARCHAR2 (30)  NOT NULL ,
    anio_fab_ins         NUMBER (4)  NOT NULL ,
    deterioro_ins        NUMBER (1)  NOT NULL ,
    estado_ins           VARCHAR2 (30)  NOT NULL ,
    tipo_ins             NUMBER (1)  NOT NULL ,
    fec_ingreso_ins      DATE  NOT NULL ,
    encordado_cuerda_ins VARCHAR2 (30) ,
    num_cuerdas_ins      NUMBER (2) ,
    tipo_parche_ins      VARCHAR2 (30) ,
    diam_perc_ins        NUMBER (2) ,
    siste_llave_ins      VARCHAR2 (30) ,
    num_llave_ins        NUMBER (2)
)
;

ALTER TABLE INSTRUMENTO
    ADD CONSTRAINT INSTRUMENTO_PK PRIMARY KEY ( cod_ins ) ;

ALTER TABLE ID_TIPO
    ADD CONSTRAINT ID_TIPO_INSTRUMENTO_FK FOREIGN KEY
        (
         INSTRUMENTO_cod_ins
            )
        REFERENCES INSTRUMENTO
            (
             cod_ins
                )
;

ALTER TABLE INSTRUMENTO
    ADD CONSTRAINT INSTRUMENTO_CLIENTE_FK FOREIGN KEY
        (
         CLIENTE_rut_cli
            )
        REFERENCES CLIENTE
            (
             rut_cli
                )
;

CREATE OR REPLACE TRIGGER FKNTO_INSTRUMENTO
BEFORE UPDATE OF CLIENTE_rut_cli
       ON INSTRUMENTO
           FOR EACH ROW
BEGIN
 IF :old.CLIENTE_rut_cli IS NOT NULL THEN
  raise_application_error(-20225,'Non Transferable FK constraint INSTRUMENTO_CLIENTE_FK on table INSTRUMENTO is violated');
END IF;
END;
/



-- Informe de Resumen de Oracle SQL Developer Data Modeler:
--
-- CREATE TABLE                             3
-- CREATE INDEX                             0
-- ALTER TABLE                              5
-- CREATE VIEW                              0
-- ALTER VIEW                               0
-- CREATE PACKAGE                           0
-- CREATE PACKAGE BODY                      0
-- CREATE PROCEDURE                         0
-- CREATE FUNCTION                          0
-- CREATE TRIGGER                           1
-- ALTER TRIGGER                            0
-- CREATE COLLECTION TYPE                   0
-- CREATE STRUCTURED TYPE                   0
-- CREATE STRUCTURED TYPE BODY              0
-- CREATE CLUSTER                           0
-- CREATE CONTEXT                           0
-- CREATE DATABASE                          0
-- CREATE DIMENSION                         0
-- CREATE DIRECTORY                         0
-- CREATE DISK GROUP                        0
-- CREATE ROLE                              0
-- CREATE ROLLBACK SEGMENT                  0
-- CREATE SEQUENCE                          0
-- CREATE MATERIALIZED VIEW                 0
-- CREATE MATERIALIZED VIEW LOG             0
-- CREATE SYNONYM                           0
-- CREATE TABLESPACE                        0
-- CREATE USER                              0
-- 
-- DROP TABLESPACE                          0
-- DROP DATABASE                            0
-- 
-- REDACTION POLICY                         0
-- 
-- ORDS DROP SCHEMA                         0
-- ORDS ENABLE SCHEMA                       0
-- ORDS ENABLE OBJECT                       0
-- 
-- ERRORS                                   0
-- WARNINGS                                 0
