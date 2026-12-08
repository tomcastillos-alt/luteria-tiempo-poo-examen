package org.example.luteria.model.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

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


    public void mensaje(String mensaje, boolean esError){
        ///lblMensaje.setText(mensaje == null ? "" : mensaje);
        ///lblMensaje.setTextFill(esError ? Color.RED : Color.GREEN);
        ///lblMensaje.setVisible(mensaje != null && ! mensaje.isEmpty());
    }

}
