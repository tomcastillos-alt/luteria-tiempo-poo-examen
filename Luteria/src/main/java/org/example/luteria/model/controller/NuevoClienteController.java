package org.example.luteria.model.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.luteria.model.dao.ClienteDao;
import org.example.luteria.model.dao.ClienteDaoImpl;
import org.example.luteria.model.dao.PersistenciaException;
import org.example.luteria.model.model.Cliente;

import java.awt.event.ActionEvent;
import java.util.List;

public class NuevoClienteController {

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

    private ClienteDaoImpl clienteDao;
    private Cliente clienteMemoria;

    @FXML
    private void initialize(){
        lblRegistroError.setVisible(false);
        lblRegistroError.setText("");

    }

    public void setClienteDao(ClienteDaoImpl clienteDao){
        this.clienteDao = clienteDao;
    }

    public Cliente getClienteMemoria(){
        return clienteMemoria;
    }

    @FXML
    private void onGuardarCliente(ActionEvent event){
        lblRegistroError.setVisible(false);

        try{
            Cliente nuevoCliente = new Cliente(
                    txtRutRegistro.getText().trim(),
                    txtNombreRegistro.getText().trim(),
                    txtTelRegistro.getText().trim(),
                    txtCorreoRegistro.getText().trim(),
                    txtDirRegistro.getText().trim()
            );
            if(clienteDao !=null){
                clienteDao.insertar(nuevoCliente);
            }
            this.clienteMemoria = nuevoCliente;
            lblRegistroError.setVisible(true);
            lblRegistroError.setText("Cliente guardado!");
            cerrar();
        }catch (IllegalArgumentException e){
            error(e.getMessage());
        }catch (PersistenciaException e){
            error("Error al guardar nuevo cliente: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar(ActionEvent event){
        cerrar();
    }

    private void cerrar(){
        Stage stage = (Stage) btnCancelarRegistro.getScene().getWindow();
        stage.close();
    }

    private void error(String mensaje){
        lblRegistroError.setText(mensaje);
        lblRegistroError.setVisible(true);
    }



}
