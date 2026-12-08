package org.example.luteria.model.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Button btnGuardarCliente;

    @FXML
    private Button btnGuardarYRegistrarInstrumento;

    @FXML
    private Button btnLimpiarCliente;

    @FXML
    private TableColumn<?, ?> colClienteCorreo;

    @FXML
    private TableColumn<?, ?> colClienteDir;

    @FXML
    private TableColumn<?, ?> colClienteNombre;

    @FXML
    private TableColumn<?, ?> colClienteRut;

    @FXML
    private TableColumn<?, ?> colClienteTel;

    @FXML
    private TableColumn<?, ?> colHistCodigo;

    @FXML
    private TableColumn<?, ?> colHistCosto;

    @FXML
    private TableColumn<?, ?> colHistEstado;

    @FXML
    private TableColumn<?, ?> colHistFecha;

    @FXML
    private TableColumn<?, ?> colHistInstrumento;

    @FXML
    private TableColumn<?, ?> colHistTipo;

    @FXML
    private Label lblActivasTaller;

    @FXML
    private Label lblMensajeCliente;

    @FXML
    private Label lblTituloHistorial;

    @FXML
    private Label lblTotalClientes;

    @FXML
    private Label lblTotalInvertido;

    @FXML
    private Label lblTotalPiezas;

    @FXML
    private Tab tabGestionClientes;

    @FXML
    private TabPane tabPanePrincipal;

    @FXML
    private Tab tabPanelPrincipal;

    @FXML
    private Tab tabRegistrarInstrumento;

    @FXML
    private TextField txtCorreo;

    @FXML
    private TextField txtDireccion;

    @FXML
    private TextField txtNombreCompleto;

    @FXML
    private TextField txtRutCliente;

    @FXML
    private TextField txtTelefonoCliente;



    public void mensaje(String mensaje, boolean esError){
        ///lblMensaje.setText(mensaje == null ? "" : mensaje);
        ///lblMensaje.setTextFill(esError ? Color.RED : Color.GREEN);
        ///lblMensaje.setVisible(mensaje != null && ! mensaje.isEmpty());
    }
}
