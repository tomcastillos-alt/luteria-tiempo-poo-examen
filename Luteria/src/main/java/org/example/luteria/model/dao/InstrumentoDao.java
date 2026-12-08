package org.example.luteria.model.dao;

import org.example.luteria.model.model.Instrumento;

import java.util.List;

public interface InstrumentoDao {
    List<Instrumento> obtenerTodos() throws PersistenciaException;

    void insertar(Instrumento instrumento) throws PersistenciaException;

    void actualizar(Instrumento instrumento) throws PersistenciaException;

    void eliminar(Instrumento instrumento) throws PersistenciaException;

}
