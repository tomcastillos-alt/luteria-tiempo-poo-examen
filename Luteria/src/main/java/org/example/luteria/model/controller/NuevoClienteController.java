package org.example.luteria.model.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.luteria.model.dao.ClienteDao;
import org.example.luteria.model.dao.PersistenciaException;
import org.example.luteria.model.model.Cliente;

import java.util.List;

public class NuevoClienteController implements ClienteDao {

    @FXML
    private Button btnCancelarRegistro;

    @FXML
    private Button btnGuardarClienteRegistro;

    @FXML
    private Label lblRegistroError;

    @FXML
    private TextField txtCorreoRegistro;

    @FXML
    private TextField txtDirRegistro;

    @FXML
    private TextField txtNombreRegistro;

    @FXML
    private TextField txtRutRegistro;

    @FXML
    private TextField txtTelRegistro;



    @Override
    public List<Cliente> obtenerTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void insertar(Cliente cliente) throws PersistenciaException {

    }

    @Override
    public void actualizar(Cliente cliente) throws PersistenciaException {

    }

    @Override
    public void eliminar(Cliente cliente) throws PersistenciaException {

    }
}
