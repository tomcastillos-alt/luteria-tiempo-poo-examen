package org.example.luteria.model.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Button btnAgregarCliente;

    @FXML
    private Button btnAvanzarEstado;

    @FXML
    private Button btnCalcularPresupuesto;

    @FXML
    private Button btnEliminarInstrumento;

    @FXML
    private Button btnGuardarCliente;

    @FXML
    private Button btnGuardarInstrumento;

    @FXML
    private Button btnGuardarYRegistrarInstrumento;

    @FXML
    private Button btnLimpiarCliente;

    @FXML
    private Button btnLimpiarFiltros;

    @FXML
    private Button btnLimpiarFormulario;

    @FXML
    private Button btnVerResumen;

    @FXML
    private ComboBox<?> cmbFiltroEstado;

    @FXML
    private ComboBox<?> cmbFiltroTipo;

    @FXML
    private ComboBox<?> cmbSelCliente;

    @FXML
    private ComboBox<?> cmbSistemaLlaves;

    @FXML
    private ComboBox<?> cmbTipoEncordado;

    @FXML
    private ComboBox<?> cmbTipoInstrumento;

    @FXML
    private ComboBox<?> cmbTipoParche;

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
    private TableColumn<?, ?> colCodigo;

    @FXML
    private TableColumn<?, ?> colCosto;

    @FXML
    private TableColumn<?, ?> colEstado;

    @FXML
    private TableColumn<?, ?> colFechaIngreso;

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
    private TableColumn<?, ?> colInstumento;

    @FXML
    private TableColumn<?, ?> colRutCustodio;

    @FXML
    private TableColumn<?, ?> colTipo;

    @FXML
    private Label lblActivasTaller;

    @FXML
    private Label lblContadorTabla;

    @FXML
    private Label lblCostoEstimado;

    @FXML
    private Label lblCupoCuerda;

    @FXML
    private Label lblCupoPercusion;

    @FXML
    private Label lblCupoViento;

    @FXML
    private Label lblMensajeCliente;

    @FXML
    private Label lblMensajeInstrumento;

    @FXML
    private Label lblTituloHistorial;

    @FXML
    private Label lblTotalClientes;

    @FXML
    private Label lblTotalInvertido;

    @FXML
    private Label lblTotalPiezas;

    @FXML
    private Spinner<?> spnGradoDeterioro;

    @FXML
    private Tab tabGestionClientes;

    @FXML
    private TabPane tabPanePrincipal;

    @FXML
    private Tab tabPanelPrincipal;

    @FXML
    private Tab tabRegistrarInstrumento;

    @FXML
    private TextField txtAnioFabricacion;

    @FXML
    private TextField txtBuscarInstrumento;

    @FXML
    private TextField txtCodigoRestauracion;

    @FXML
    private TextField txtCorreo;

    @FXML
    private TextField txtDiametroParche;

    @FXML
    private TextField txtDireccion;

    @FXML
    private DatePicker txtFechaIngreso;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtNombreCompleto;

    @FXML
    private TextField txtNombreInstrumento;

    @FXML
    private TextField txtNumeroCuerdas;

    @FXML
    private TextField txtNumeroLlaves;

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
