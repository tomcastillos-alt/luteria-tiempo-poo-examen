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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.example.luteria.model.dao.*;
import org.example.luteria.model.model.*;
import org.example.luteria.model.utils.Paths;
import org.example.luteria.model.utils.Validaciones;

import java.io.IOException;
import java.time.LocalDate;

public class MainController {

    private final InstrumentoDao dao = new JdbcInstrumentoDao();
    private final ClienteDao clienteDao = new ClienteDaoImpl();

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
    private GridPane panelCuerdaAntigua;

    @FXML
    private GridPane panelPercusionAntigua;

    @FXML
    private GridPane panelVientoMadera;

    @FXML
    private Label pista;

    @FXML
    private Spinner<Integer> spnGradoDeterioro;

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
    private final ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private Instrumento instrumentoEnEdicion;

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

        SpinnerValueFactory<Integer> factoryDeterioro =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 5, 1);

        spnGradoDeterioro.setValueFactory(factoryDeterioro);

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
        cmbSelCliente.setItems(clientes);

        configurarTabla();
        filtro = new FilteredList<>(instrumentos, instrumento -> true);
        tblInstrumentos.setItems(filtro);

        configurarSeleccion();

        txtBuscarInstrumento.textProperty().addListener((o, a, b) -> aplicarFiltro());
        cmbFiltroTipo.valueProperty().addListener((o, a, b) -> aplicarFiltro());
        cmbFiltroEstado.valueProperty().addListener((o, a, b) -> aplicarFiltro());

        // implementation de mostrar panel
        cmbTipoInstrumento.valueProperty().addListener((obs, anterior, nuevo) -> mostrarPanel(nuevo));
        mostrarPanel(null);

        btnVerResumen.setDisable(true);
        btnEliminarInstrumentoHistorial.setDisable(true);
        btnAvanzarEstadoHistorial.setDisable(true);

        cargarClientes();
        cargarInstrumentos();

        txtCodigoRestauracion.setEditable(false);
        txtCodigoRestauracion.setText(generarCodigo());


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

// panel 2

    private void mostrarPanel(Instrumento.TipoInstrumento tipo){
        mostrar(panelCuerdaAntigua,tipo == Instrumento.TipoInstrumento.CUERDA);
        mostrar(panelVientoMadera,tipo == Instrumento.TipoInstrumento.VIENTO);
        mostrar(panelPercusionAntigua,tipo == Instrumento.TipoInstrumento.PERCUSION);
        mostrar(pista, tipo == null);
    }

    private static void mostrar(Region panel, boolean visible) {
        panel.setVisible(visible);
        panel.setManaged(visible);
    }

    @FXML
    public void btnAgregarCliente(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(Paths.NUEVO_CLIENTE));
            Scene scene = new Scene(loader.load());
            NuevoClienteController controlador = loader.getController();
            controlador.setClienteDao(new ClienteDaoImpl());

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.initOwner(tblInstrumentos.getScene().getWindow());
            stage.setTitle("Nuevo Cliente");
            stage.setScene(scene);
            stage.showAndWait();

            Cliente nuevo = controlador.getClienteMemoria();
            if (nuevo != null) {
                cmbSelCliente.getItems().add(nuevo);
                cmbSelCliente.setValue(nuevo);
                lblMensajeCliente.setText("Cliente registrado: " + nuevo.getNombre());
            }
        } catch (IOException ee) {
            throw new RuntimeException("No se pudo abrir el modal de cliente", ee);
        }
    }

    @FXML
    void btnActualizarInstrumento(ActionEvent event) {
        Instrumento seleccionado = tblInstrumentos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensajeInstrumento.setText("Selecciona un instrumento de la tabla para editar.");
            return;
        }

        instrumentoEnEdicion = seleccionado;

        txtCodigoRestauracion.setText(seleccionado.getCodigo());
        txtNombreInstrumento.setText(seleccionado.getNombre());
        txtMarca.setText(seleccionado.getMarca());
        txtAnioFabricacion.setText(String.valueOf(seleccionado.getAnioFabricacion()));
        spnGradoDeterioro.getValueFactory().setValue(seleccionado.getGradoDeterioro());
        txtFechaIngreso.setValue(LocalDate.parse(seleccionado.getFechaIngreso(), Validaciones.SALIDA));

        cmbSelCliente.setValue(null);
        for (Cliente c : cmbSelCliente.getItems()) {
            if (c.getRut().equals(seleccionado.getRutCliente())) {
                cmbSelCliente.setValue(c);
                break;
            }
        }

        Instrumento.TipoInstrumento tipo = tipoInstrumento(seleccionado);
        cmbTipoInstrumento.setValue(tipo);

        switch (tipo) {
            case CUERDA -> {
                CuerdaAntigua cuerda = (CuerdaAntigua) seleccionado;
                txtNumeroCuerdas.setText(String.valueOf(cuerda.getNumCuerdas()));
                cmbTipoEncordado.setValue(CuerdaAntigua.TipoEncordado.configurar(cuerda.getEncordado()));
            }
            case VIENTO -> {
                VientoMadera viento = (VientoMadera) seleccionado;
                txtNumeroLlaves.setText(String.valueOf(viento.getNumLlave()));
                cmbSistemaLlaves.setValue(VientoMadera.TipoLlave.configurar(viento.getSisteLlave()));
            }
            case PERCUSION -> {
                PercusionAntigua percusion = (PercusionAntigua) seleccionado;
                txtDiametroParche.setText(String.valueOf(percusion.getDiametroCm()));
                cmbTipoParche.setValue(PercusionAntigua.TipoParche.configurar(percusion.getTipoParche()));
            }
        }

        tabPanePrincipal.getSelectionModel().select(tabRegistrarInstrumento);
        lblMensajeInstrumento.setText("Editando " + seleccionado.getCodigo());
    }

    @FXML
    public void btnCalcularPresupuesto(ActionEvent actionEvent) {
        try {
            Instrumento instrumento = construirInstrumentoDesdeFormulario();
            int costo = instrumento.calcularCostoRestauracion();
            lblCostoEstimado.setText(String.format("$ %,d CLP", costo));
            lblMensajeInstrumento.setText("Costo estimado para " + instrumento.getNombre());
        } catch (IllegalArgumentException e) {
            lblCostoEstimado.setText("-");
            lblMensajeInstrumento.setText(mensajeError(e));
        }
    }

    public void btnLimpiarFormulario(ActionEvent actionEvent) {
        txtCodigoRestauracion.clear();
        txtNombreInstrumento.clear();
        txtMarca.clear();
        txtAnioFabricacion.clear();
        txtNumeroCuerdas.clear();
        txtNumeroLlaves.clear();
        txtDiametroParche.clear();
        txtFechaIngreso.setValue(null);

        cmbSelCliente.setValue(null);
        cmbTipoEncordado.setValue(null);
        cmbSistemaLlaves.setValue(null);
        cmbTipoParche.setValue(null);
        cmbTipoInstrumento.setValue(null);

        spnGradoDeterioro.getValueFactory().setValue(1);
        lblCostoEstimado.setText("Costo estimado: $0");
        lblMensajeInstrumento.setText("");
        mostrarPanel(null);
    }

    @FXML
    public void btnGuardarInstrumento(ActionEvent actionEvent) {
        Instrumento instrumento;
        try {
            instrumento = construirInstrumentoDesdeFormulario();
        } catch (IllegalArgumentException e) {
            lblMensajeInstrumento.setText(mensajeError(e));
            return;
        }

        boolean editando = instrumentoEnEdicion != null;
        try {
            if (editando) {
                dao.actualizar(instrumento);

                int indice = instrumentos.indexOf(instrumentoEnEdicion);
                if (indice >= 0) {
                    instrumentos.set(indice, instrumento);
                } else {
                    instrumentos.add(instrumento);
                }
            } else {
                dao.insertar(instrumento);
                instrumentos.add(instrumento);
            }
        } catch (PersistenciaException e) {
            lblMensajeInstrumento.setText("Error al guardar: " + e.getMessage());
            return;
        }

        instrumentoEnEdicion = null;
        txtCodigoRestauracion.setText(generarCodigo());
        aplicarFiltro();
        actualizarResumen();
        btnLimpiarFormulario(null);
        lblMensajeInstrumento.setText(editando
                ? "Instrumento actualizado correctamente."
                : "Instrumento guardado correctamente.");

    }

    private void cargarClientes() {
        try {
            clientes.setAll(clienteDao.obtenerTodos());
        } catch (PersistenciaException e) {
            lblMensajeCliente.setText("No se pudieron cargar los clientes: " + e.getMessage());
        }
    }

    private void cargarInstrumentos() {
        try {
            instrumentos.setAll(dao.obtenerTodos());
        } catch (PersistenciaException e) {
            lblMensajeInstrumento.setText("No se pudieron cargar los instrumentos: " + e.getMessage());
        }
        aplicarFiltro();
    }

    private String generarCodigo() {
        int anio = LocalDate.now().getYear() % 100;
        String prefijo = String.format("LDT-%02d-", anio);

        int mayor = 0;
        for (Instrumento i : instrumentos) {
            String codigo = i.getCodigo();
            if (codigo.startsWith(prefijo)) {
                try {
                    mayor = Math.max(mayor, Integer.parseInt(codigo.substring(prefijo.length())));
                } catch (NumberFormatException ignored) {

                }
            }
        }
        return prefijo + String.format("%04d", mayor + 1);
    }



    //Validadores
    private static int parseEntero(String valor, String campo) {
        try {
            return Integer.parseInt(valor == null ? "" : valor.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo " + campo + " debe ser un número entero.");
        }
    }

    private static String mensajeError(IllegalArgumentException e) {
        return e.getMessage() == null ? "Revisa los datos ingresados." : e.getMessage();
    }

    private Instrumento construirInstrumentoDesdeFormulario() {
        Cliente cliente = cmbSelCliente.getValue();
        if (cliente == null) {
            throw new IllegalArgumentException("Debes seleccionar un cliente.");
        }

        Instrumento.TipoInstrumento tipo = cmbTipoInstrumento.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Debes seleccionar un tipo de instrumento.");
        }

        String codigo = instrumentoEnEdicion != null
                ? instrumentoEnEdicion.getCodigo()
                : txtCodigoRestauracion.getText().trim();
        if (codigo.isEmpty()) {
            codigo = generarCodigo();
        }
        codigo = Validaciones.validarCodigo(codigo);

        String nombre = txtNombreInstrumento.getText();
        String marca = txtMarca.getText();
        int anio = parseEntero(txtAnioFabricacion.getText(), "año de fabricación");
        int deterioro = spnGradoDeterioro.getValue();

        if (txtFechaIngreso.getValue() == null) {
            throw new IllegalArgumentException("La fecha de ingreso es obligatoria.");
        }
        String fecha = Validaciones.SALIDA.format(txtFechaIngreso.getValue());

        Instrumento instrumento;
        switch (tipo) {
            case CUERDA -> {
                if (cmbTipoEncordado.getValue() == null) {
                    throw new IllegalArgumentException("Debes seleccionar el tipo de encordado.");
                }
                int numCuerdas = parseEntero(txtNumeroCuerdas.getText(), "número de cuerdas");
                instrumento = new CuerdaAntigua(codigo, nombre, marca, anio, deterioro, fecha,
                        cliente.getRut(), cmbTipoEncordado.getValue().getDescripcion(), numCuerdas);
            }
            case VIENTO -> {
                if (cmbSistemaLlaves.getValue() == null) {
                    throw new IllegalArgumentException("Debes seleccionar el sistema de llaves.");
                }
                int numLlaves = parseEntero(txtNumeroLlaves.getText(), "número de llaves");
                instrumento = new VientoMadera(codigo, nombre, marca, anio, deterioro, fecha,
                        cliente.getRut(), cmbSistemaLlaves.getValue().getDescripcion(), numLlaves);
            }
            case PERCUSION -> {
                if (cmbTipoParche.getValue() == null) {
                    throw new IllegalArgumentException("Debes seleccionar el tipo de parche.");
                }
                int diametro = parseEntero(txtDiametroParche.getText(), "diámetro");
                instrumento = new PercusionAntigua(codigo, nombre, marca, anio, deterioro, fecha,
                        cliente.getRut(), cmbTipoParche.getValue().getDescripcion(), diametro);
            }
            default -> throw new IllegalArgumentException("Tipo de instrumento no soportado.");
        }

            if (instrumentoEnEdicion != null) {
           instrumento.restaurarEstado(instrumentoEnEdicion.getEstado());
        }
        return instrumento;
    }
}
