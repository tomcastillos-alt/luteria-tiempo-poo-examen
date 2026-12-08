package org.example.luteria.model.dao;

public class PersistenciaException extends Exception {
    private static final long serialVersionUID = 1L;

    public PersistenciaException(String mensage) {
        super(mensage);
    }

    public PersistenciaException (String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
