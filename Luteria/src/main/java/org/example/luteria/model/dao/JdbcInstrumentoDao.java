package org.example.luteria.model.dao;

import org.example.luteria.model.model.Instrumento;

import java.util.List;

public class JdbcInstrumentoDao implements InstrumentoDao{

    @Override
    public List<Instrumento> obtenerTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void insertar(Instrumento instrumento) throws PersistenciaException {

    }

    @Override
    public void actualizar(Instrumento instrumento) throws PersistenciaException {

    }

    @Override
    public void eliminar(Instrumento instrumento) throws PersistenciaException {

    }
}
