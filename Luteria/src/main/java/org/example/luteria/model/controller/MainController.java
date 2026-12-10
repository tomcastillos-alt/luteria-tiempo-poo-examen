package org.example.luteria.model.controller;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Region;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.example.luteria.model.dao.InstrumentoDao;
import org.example.luteria.model.dao.PersistenciaException;
import org.example.luteria.model.model.*;
import org.example.luteria.model.utils.Paths;
import org.example.luteria.model.utils.Validaciones;

import java.io.IOException;
import java.util.List;

public class MainController implements InstrumentoDao {

    private final InstrumentoDao dao =null;

    @FXML
    private Button btnAgregarCliente;

    @FXML
    private Label lblSeleccionado;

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

    @FXML private Button btnEliminarInstrumentoHistorial;
    @FXML private Button btnAvanzarEstadoHistorial;

    @FXML
    private Button btnLimpiarFiltros;

    @FXML
    private Button btnLimpiarFiltrosPanel;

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
    private TableView<Instrumento> tblInstrumentos;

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
    private Label pista;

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

    private final ObservableList<Instrumento> instrumentos = FXCollections.observableArrayList();
    private FilteredList<Instrumento> filtro;

    @FXML
    private void initialize(){
        cmbFiltroEstado.getItems().setAll(Validaciones.ConfigurarEstado.values());
        cmbFiltroEstado.getItems().add(null);
        //opción todos sirve para cuando no hay nada seleccionado en filtro
        cmbFiltroEstado.setConverter(new StringConverter<>() {
            @Override
            public String toString(Validaciones.ConfigurarEstado estado) {
                return estado == null ? "Todos" : estado.getDescripcion();
            }

            @Override
            public Validaciones.ConfigurarEstado fromString(String texto) {
                return null;
            }
        });

        cmbFiltroTipo.getItems().setAll(Instrumento.TipoInstrumento.values());
        cmbFiltroTipo.getItems().add(null);
        cmbFiltroTipo.setConverter(new StringConverter<>() {
            @Override
            public String toString(Instrumento.TipoInstrumento tipo) {
                return tipo == null ? "Todos" : tipo.getDescripcion();
            }

            @Override
            public Instrumento.TipoInstrumento fromString(String texto) {
                return null;
            }
        });

        cmbSistemaLlaves.getItems().setAll(VientoMadera.TipoLlave.values());
        cmbTipoEncordado.getItems().setAll(CuerdaAntigua.TipoEncordado.values());
        cmbTipoParche.getItems().setAll(PercusionAntigua.TipoParche.values());
        cmbTipoInstrumento.getItems().setAll(Instrumento.TipoInstrumento.values());

        configurarTabla();
        filtro = new FilteredList<>(instrumentos, instrumento -> true);
        tblInstrumentos.setItems(filtro);

        configurarSeleccion();

        txtBuscarInstrumento.textProperty().addListener((o, a, b) -> aplicarFiltro());
        cmbFiltroTipo.valueProperty().addListener((o, a, b) -> aplicarFiltro());
        cmbFiltroEstado.valueProperty().addListener((o, a, b) -> aplicarFiltro());

        btnVerResumen.setDisable(true);
        btnEliminarInstrumentoHistorial.setDisable(true);
        btnAvanzarEstadoHistorial.setDisable(true);


    }

    private void configurarTabla() {
        colCodigo.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getCodigo()));
        colInstumento.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNombre()));
        colRutCustodio.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getRutCliente()));
        colFechaIngreso.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getFechaIngreso()));
        colEstado.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getEstado()));
        colCosto.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().calcularCostoRestauracion()));
        colTipo.setCellValueFactory(c -> new ReadOnlyStringWrapper(tipoInstrumento(c.getValue()).getDescripcion()));

        
    }

    private void configurarSeleccion() {
        tblInstrumentos.getSelectionModel().selectedItemProperty().addListener((o, a, b) -> actualizarBotones(b));
    }

    private void actualizarBotones(Instrumento b) {
        boolean hay = b != null;
        boolean ultimo = hay && b.getEstado().equals(Validaciones.ConfigurarEstado.DEVUELTO.getDescripcion());
        btnVerResumen.setDisable(!hay);
        btnEliminarInstrumentoHistorial.setDisable(!hay || ultimo);
        btnAvanzarEstadoHistorial.setDisable(!hay || ultimo);
        lblSeleccionado.setText("Seleccionado: " + (hay ? b.getNombre() : "N/A"));
    }

    private Instrumento.TipoInstrumento tipoInstrumento(Instrumento i) {
        if (i instanceof CuerdaAntigua) return Instrumento.TipoInstrumento.CUERDA;
        if (i instanceof VientoMadera)  return Instrumento.TipoInstrumento.VIENTO;
        return Instrumento.TipoInstrumento.PERCUSION;
    }

    private void aplicarFiltro(){
        String buscar = txtBuscarInstrumento.getText() == null ? "": txtBuscarInstrumento.getText().trim().toLowerCase();
        var tipo = cmbFiltroTipo.getValue();
        Validaciones.ConfigurarEstado estado = cmbFiltroEstado.getValue();

        filtro.setPredicate(i -> {
            boolean coincideTexto = buscar.isBlank()
                    || i.getCodigo().toLowerCase().contains(buscar)
                    || i.getNombre().toLowerCase().contains(buscar)
                    || i.getMarca().toLowerCase().contains(buscar);
            boolean coincideTipo = tipo == null || tipoInstrumento(i) == tipo;
            boolean coincideEstado = estado == null || i.getEstado().equals(estado.getDescripcion());
            return coincideTexto && coincideTipo && coincideEstado;
        });
        actualizarResumen();
    }

    private void actualizarResumen() {
        int cuerdas = 0;
        int vientos = 0;
        int percusiones = 0;

        for (Instrumento i : instrumentos) {
            if (i.getEstado().equals(Validaciones.ConfigurarEstado.DEVUELTO.getDescripcion())) {
                continue;
            }
            if (i instanceof CuerdaAntigua) {
                cuerdas++;
            } else if (i instanceof VientoMadera) {
                vientos++;
            } else {
                percusiones++;
            }
        }

        lblContadorTabla.setText("MOSTRANDO " + filtro.size() + " INSTRUMENTOS");
        lblCupoCuerda.setText("Cuerda Antigua: " + cuerdas);
        lblCupoViento.setText("Viento Madera: " + vientos);
        lblCupoPercusion.setText("Percusión Antigua: " + percusiones);
    }


    @FXML
    private void verResumen(ActionEvent e) {
        Instrumento i = tblInstrumentos.getSelectionModel().getSelectedItem();
        if (i == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(Paths.RESUMEN_TECNICO));
            Scene scene = new Scene(loader.load());
            ResumenTecnicoController resumen = loader.getController();
            resumen.setDatos(i, null);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.initOwner(tblInstrumentos.getScene().getWindow());
            stage.setTitle("Ficha técnica");
            stage.setScene(scene);
            stage.showAndWait();
        } catch (IOException ee) {
            throw new RuntimeException("No se pudo abrir la ficha técnica", ee);
        }
    }

    @FXML
    private void btnEliminarInstrumentoHistorial(ActionEvent e) {
        Instrumento i = tblInstrumentos.getSelectionModel().getSelectedItem();
        if (i == null){
            return;
        }
        if (i.getEstado().equals(Validaciones.ConfigurarEstado.DEVUELTO.getDescripcion())){
            return;
        }
        instrumentos.remove(i);
        actualizarResumen();
    }

    @FXML
    private void avanzarEstado(ActionEvent e) {
        Instrumento i = tblInstrumentos.getSelectionModel().getSelectedItem();
        if (i == null){
            return;
        }

        Validaciones.ConfigurarEstado actual = Validaciones.ConfigurarEstado.configurar(i.getEstado());
        Validaciones.ConfigurarEstado[] estados = Validaciones.ConfigurarEstado.values();
        if (actual.ordinal() == estados.length - 1){
            return;
        }

        i.setEstado(estados[actual.ordinal() + 1].getDescripcion());
        tblInstrumentos.refresh();
        actualizarBotones(i);
        actualizarResumen();
    }

    @FXML
    private void limpiarFiltrosPanel(ActionEvent e) {
        txtBuscarInstrumento.clear();
        cmbFiltroTipo.setValue(null);
        cmbFiltroEstado.setValue(null);
        aplicarFiltro();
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
