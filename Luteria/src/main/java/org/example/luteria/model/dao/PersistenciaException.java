package org.example.luteria.model.dao;

import java.io.Serial;

public class PersistenciaException extends RuntimeException {


    @Serial
    private static final long serialVersionUID = 1L;
    public PersistenciaException(String message) {
        super(message);
    }

    public PersistenciaException(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
