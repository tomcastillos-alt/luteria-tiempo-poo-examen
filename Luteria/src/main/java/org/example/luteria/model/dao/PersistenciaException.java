package org.example.luteria.model.dao;

import java.io.Serial;

public class PersistenciaException extends RuntimeException {


    @Serial
    private static final long serialVersionUID = 1L; /// He visto que el profe usa esto. Al googlearlo sale que es buena practica porque es como una etiqueta de version que le permite a java aseugrarse de que aun es compatible
    public PersistenciaException(String message) {
        super(message);
    }

    public PersistenciaException(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
