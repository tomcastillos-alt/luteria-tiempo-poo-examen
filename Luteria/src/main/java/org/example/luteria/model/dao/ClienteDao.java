package org.example.luteria.model.dao;

import org.example.luteria.model.model.Cliente;

import java.util.List;

public interface ClienteDao {

    List<Cliente> obtenerTodos() throws PersistenciaException;

    void insertar(Cliente cliente) throws PersistenciaException;

    void actualizar(Cliente cliente) throws PersistenciaException;

    void eliminar(Cliente cliente) throws PersistenciaException;
}
