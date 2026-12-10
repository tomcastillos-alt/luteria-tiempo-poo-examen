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
import org.example.luteria.model.dao.InstrumentoDao;
import org.example.luteria.model.dao.PersistenciaException;
import org.example.luteria.model.model.*;
import org.example.luteria.model.utils.Validaciones;

import java.util.List;

public class MainController implements InstrumentoDao {

    @FXML
    private Button btnAgregarCliente;

    @FXML
    private Button btnAvanzarEstado;

    @FXML
    private Button btnCalcularPresupuesto;

    @FXML
    private Button btnEliminarCliente;

    @FXML
    private Button btnEliminarInstrumento;

    @FXML
    private Button btnGuardarInstrumento;

    @FXML
    private Button btnLimpiarFiltros;

    @FXML
    private Button btnLimpiarFormulario;

    @FXML
    private Button btnRegistrarNuevoCliente;

    @FXML
    private Button btnVerResumen;

    @FXML
    private ComboBox<Validaciones.ConfigurarEstado> cmbFiltroEstado;

    @FXML
    private ComboBox<Instrumento.TipoInstrumento> cmbFiltroTipo;

    @FXML
    private ComboBox<Cliente> cmbSelCliente;

    @FXML
    private ComboBox<VientoMadera.TipoLlave> cmbSistemaLlaves;

    @FXML
    private ComboBox<CuerdaAntigua.TipoEncordado> cmbTipoEncordado;

    @FXML
    private ComboBox<Instrumento.TipoInstrumento> cmbTipoInstrumento;

    @FXML
    private ComboBox<PercusionAntigua.TipoParche> cmbTipoParche;

    @FXML
    private TableColumn<Cliente, String> colClienteCorreo;

    @FXML
    private TableColumn<Cliente, String> colClienteDir;

    @FXML
    private TableColumn<Cliente, String> colClienteNombre;

    @FXML
    private TableColumn<Cliente, String> colClienteRut;

    @FXML
    private TableColumn<Cliente, Integer> colClienteTel;

    @FXML
    private TableColumn<Instrumento, String> colCodigo;

    @FXML
    private TableColumn<Instrumento, Integer> colCosto;

    @FXML
    private TableColumn<Instrumento, String> colEstado;

    @FXML
    private TableColumn<Instrumento, String> colFechaIngreso;

    @FXML
    private TableColumn<Instrumento, String> colHistCodigo;

    @FXML
    private TableColumn<Instrumento, Integer> colHistCosto;

    @FXML
    private TableColumn<Instrumento, String > colHistEstado;

    @FXML
    private TableColumn<Instrumento, String> colHistFecha;

    @FXML
    private TableColumn<Instrumento, String> colHistInstrumento;

    @FXML
    private TableColumn<Instrumento, String> colHistTipo;

    @FXML
    private TableColumn<Instrumento, String> colInstumento;

    @FXML
    private TableColumn<Instrumento, String> colRutCustodio;

    @FXML
    private TableColumn<Instrumento, String> colTipo;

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
    private Label lblMensajeCliente1;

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
    private TextField txtDiametroParche;

    @FXML
    private DatePicker txtFechaIngreso;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtNombreInstrumento;

    @FXML
    private TextField txtNumeroCuerdas;

    @FXML
    private TextField txtNumeroLlaves;

    @FXML
    private void initialize(){
        cmbFiltroEstado.getItems().setAll(Validaciones.ConfigurarEstado.values());
        cmbSistemaLlaves.getItems().setAll(VientoMadera.TipoLlave.values());
        cmbTipoEncordado.getItems().setAll(CuerdaAntigua.TipoEncordado.values());
        cmbTipoParche.getItems().setAll(PercusionAntigua.TipoParche.values());
        cmbTipoInstrumento.getItems().setAll(Instrumento.TipoInstrumento.values());
        cmbFiltroTipo.getItems().setAll(Instrumento.TipoInstrumento.values());

    }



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

    private void obtenerClientes(List<Cliente> lista){
        cmbSelCliente.getItems().setAll(lista);
    }
}
