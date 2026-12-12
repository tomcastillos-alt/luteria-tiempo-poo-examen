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
import org.example.luteria.model.utils.InstrumentoMapper;
import org.example.luteria.model.utils.Paths;
import org.example.luteria.model.utils.Validaciones;


import javax.swing.*;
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
    private TableView<Cliente> tblClientes;

    @FXML
    private TableView<Instrumento> tblInstrumentos;

    @FXML
    private TableView<Instrumento> tblGestionInstrumentos;

    @FXML
    private TableColumn<Cliente, String> colClienteCorreo;

    @FXML
    private TableColumn<Cliente, String> colClienteDir;

    @FXML
    private TableColumn<Cliente, String> colClienteNombre;

    @FXML
    private TableColumn<Cliente, String> colClienteRut;

    @FXML
    private TableColumn<Cliente, String> colClienteTel;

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

    private FilteredList<Instrumento> historial;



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
        configurarTablaClientes();
        configurarTablaHistorial();
        filtro = new FilteredList<>(instrumentos, instrumento -> true);
        tblInstrumentos.setItems(filtro);
        historial = new FilteredList<>(instrumentos, i -> false);
        tblGestionInstrumentos.setItems(historial);
        tblClientes.setItems(clientes);
        tblClientes.getSelectionModel().selectedItemProperty()
                .addListener((o, a, c) -> actualizarPanelClientes());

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
        txtCodigoRestauracion.setText(InstrumentoMapper.generarCodigo(instrumentos));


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

    private void configurarTablaClientes() {
        colClienteNombre.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNombre()));
        colClienteRut.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getRut()));
        colClienteTel.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTelefono()));
        colClienteCorreo.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getCorreo()));
        colClienteDir.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getDireccion()));
    }

    private void configurarTablaHistorial() {
        colHistCodigo.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getCodigo()));
        colHistInstrumento.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNombre()));
        colHistTipo.setCellValueFactory(c -> new ReadOnlyStringWrapper(tipoInstrumento(c.getValue()).getDescripcion()));
        colHistFecha.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getFechaIngreso()));
        colHistEstado.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getEstado()));
        colHistCosto.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().calcularCostoRestauracion()));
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
            Cliente cliente = clientes.stream()
                    .filter(c -> c.getRut().equals(i.getRutCliente()))
                    .findFirst()
                    .orElse(null);
            resumen.setDatos(i, cliente);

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
        ejecutar(lblMensajeInstrumento, () -> {
            Instrumento i = tblInstrumentos.getSelectionModel().getSelectedItem();
            if (i == null) {
                return;
            }
            if (i.getEstado().equals(Validaciones.ConfigurarEstado.DEVUELTO.getDescripcion())) {
                return;
            }
            dao.eliminar(i);
            instrumentos.remove(i);
            aplicarFiltro();
            lblMensajeInstrumento.setText("instrumentos eliminado correctamente");
        });

    }

    @FXML
    private void avanzarEstado(ActionEvent e) {
        avanzarEstadoInstrumento(tblInstrumentos.getSelectionModel().getSelectedItem(), lblMensajeInstrumento);
    }

    private void avanzarEstadoInstrumento(Instrumento i, Label mensajes) {
        ejecutar(mensajes, () ->{
            if (i == null) {
                mensajes.setText("Selecciona un estado para cambiar de estado");
                return;
            }

            Validaciones.ConfigurarEstado actual = Validaciones.ConfigurarEstado.configurar(i.getEstado());
            Validaciones.ConfigurarEstado[] estados = Validaciones.ConfigurarEstado.values();
            if (actual.ordinal() == estados.length - 1) {
                mensajes.setText("el estado ya esta en su etapa final");
                return;
            }

            String estadoAnterior = i.getEstado();
            String nuevoEstado = estados[actual.ordinal() + 1].getDescripcion();

            try {
                i.setEstado(nuevoEstado);
                dao.actualizar(i);
            } catch (Exception e) {
                i.setEstado(estadoAnterior);
                throw e;
            }

            tblInstrumentos.refresh();
            tblGestionInstrumentos.refresh();
            actualizarBotones(i);
            aplicarFiltro();
            actualizarPanelClientes();
            mensajes.setText("Estado actualizado a " + i.getEstado());

        });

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
        ejecutar(lblMensajeCliente, () ->{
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
                if(!cmbSelCliente.getItems().contains(nuevo)){
                    cmbSelCliente.getItems().add(nuevo);
                }
                cmbSelCliente.setValue(nuevo);
                lblMensajeCliente.setText("Cliente registrado: " + nuevo.getNombre());
            }
        });
    }

    @FXML
    void btnActualizarInstrumento(ActionEvent event) {
        ejecutar(lblMensajeInstrumento, () ->{
            Instrumento seleccionado = tblInstrumentos.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                lblMensajeInstrumento.setText("Selecciona un instrumento de la tabla para editar.");
                return;
            }                                   // línea 555
            if (seleccionado.getEstado().equals(Validaciones.ConfigurarEstado.DEVUELTO.getDescripcion())) {
                lblMensajeInstrumento.setText("No se puede editar un instrumento ya devuelto.");
                return;
            }
            instrumentoEnEdicion = seleccionado;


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
        });

    }

    private Instrumento instrumentoFormulario(){
        Cliente cliente = cmbSelCliente.getValue();

        InstrumentoMapper.datos datos = new InstrumentoMapper.datos(txtCodigoRestauracion.getText(),
                txtNombreInstrumento.getText(),
                txtMarca.getText(),
                txtAnioFabricacion.getText(),
                spnGradoDeterioro.getValue(),
                txtFechaIngreso.getValue(),
                cliente == null ? null : cliente.getRut(),
                cmbTipoInstrumento.getValue(),
                cmbTipoEncordado.getValue() == null ? null : cmbTipoEncordado.getValue().getDescripcion(),
                txtNumeroCuerdas.getText(),
                cmbSistemaLlaves.getValue() == null ? null : cmbSistemaLlaves.getValue().getDescripcion(),
                txtNumeroLlaves.getText(),
                cmbTipoParche.getValue() == null ? null : cmbTipoParche.getValue().getDescripcion(),
                txtDiametroParche.getText()
        );

        return InstrumentoMapper.construir(datos,instrumentoEnEdicion == null ? null : instrumentoEnEdicion.getCodigo(),
                instrumentoEnEdicion == null ? null : instrumentoEnEdicion.getEstado(),
                instrumentos);
    }



    @FXML
    public void btnCalcularPresupuesto(ActionEvent actionEvent) {
        ejecutar(lblMensajeInstrumento, () ->{
            Instrumento instrumento = instrumentoFormulario();
            int costo = instrumento.calcularCostoRestauracion();
            lblCostoEstimado.setText(String.format("$ %,d CLP", costo));
            lblMensajeInstrumento.setText("Costo estimado para " + instrumento.getNombre());
        });
    }

    public void btnLimpiarFormulario(ActionEvent actionEvent) {
        instrumentoEnEdicion = null;
        txtCodigoRestauracion.setText(InstrumentoMapper.generarCodigo(instrumentos));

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
        ejecutar(lblMensajeInstrumento,() ->{
            Instrumento auxiliar = instrumentoFormulario();
            boolean editando = instrumentoEnEdicion != null;
            if (editando){
                dao.actualizar(auxiliar);
                int indice = instrumentos.indexOf(instrumentoEnEdicion);
                if (indice >= 0){
                    instrumentos.set(indice,auxiliar);
                }
            }else {
                dao.insertar(auxiliar);
                instrumentos.add(auxiliar);
            }

            instrumentoEnEdicion = null;
            aplicarFiltro();
            actualizarResumen();
            btnLimpiarFormulario(null);
            lblMensajeInstrumento.setText(editando
                    ? "Instrumento actualizado correctamente."
                    : "Instrumento guardado correctamente.");
        });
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



//panel tres
    @FXML
    public void btnEliminarCliente(ActionEvent actionEvent) {
        ejecutar(lblMensajeCliente, () -> {
            Cliente c = tblClientes.getSelectionModel().getSelectedItem();
            if (c == null) {
                lblMensajeCliente.setText("Selecciona un cliente de la tabla");
                return;
            }

            boolean tieneInstrumentos = instrumentos.stream()
                    .anyMatch(i -> i.getRutCliente().equals(c.getRut()));
            if (tieneInstrumentos) {
                lblMensajeCliente.setText("No se puede eliminar: el cliente tiene instrumentos asociados");
                return;
            }

            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Eliminar cliente");
            confirmacion.setHeaderText(null);
            confirmacion.setContentText("¿Eliminar a " + c.getNombre() + " (" + c.getRut() + ")?");
            if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
                return;
            }

            clienteDao.eliminar(c);
            clientes.remove(c);
            cmbSelCliente.getItems().remove(c);
            lblMensajeCliente.setText("Cliente eliminado correctamente");
            actualizarPanelClientes();
        });
    }

    @FXML
    public void btnRegistrarNuevoCliente(ActionEvent actionEvent) {
        btnAgregarCliente(actionEvent);

    }

    @FXML
    public void btnLimpiarFiltros(ActionEvent actionEvent) {
        tblClientes.getSelectionModel().clearSelection();
        actualizarPanelClientes();
    }

    public void btnEliminarInstrumento(ActionEvent actionEvent) {
        ejecutar(lblMensajeCliente1, () -> {
            Instrumento i = tblGestionInstrumentos.getSelectionModel().getSelectedItem();
            if (i == null) {
                lblMensajeCliente1.setText("Selecciona un instrumento del historial");
                return;
            }
            if (i.getEstado().equals(Validaciones.ConfigurarEstado.DEVUELTO.getDescripcion())) {
                lblMensajeCliente1.setText("No se puede eliminar un instrumento ya devuelto");
                return;
            }

            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Eliminar instrumento");
            confirmacion.setHeaderText(null);
            confirmacion.setContentText("¿Eliminar el instrumento " + i.getCodigo() + " - " + i.getNombre() + "?");
            if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
                return;
            }
            dao.eliminar(i);
            instrumentos.remove(i);

            if (i.equals(instrumentoEnEdicion)){
                btnLimpiarFormulario(null);
            }

            aplicarFiltro();
            actualizarPanelClientes();
            lblMensajeCliente1.setText("Instrumento eliminado correctamente");

        });
    }
    @FXML
    public void btnAvanzarEstado(ActionEvent actionEvent) {
        avanzarEstadoInstrumento(tblGestionInstrumentos.getSelectionModel().getSelectedItem(), lblMensajeCliente1);
    }

    @FXML
    private void actualizarPanelClientes() {
        Cliente cliente = tblClientes.getSelectionModel().getSelectedItem();


        if (cliente == null) {
            historial.setPredicate(i -> false);
        } else {
            historial.setPredicate(i -> i.getRutCliente().equals(cliente.getRut()));
        }


        lblTotalClientes.setText("Total: " + clientes.size() + " clientes");


        if (cliente == null) {
            lblTituloHistorial.setText("HISTORIAL DE INSTRUMENTOS DE: ");
            lblTotalPiezas.setText("Total Piezas: 0");
            lblActivasTaller.setText("Activas en el taller: 0");
            lblTotalInvertido.setText("Total Invertido: $0");

            return;
        }

        lblTituloHistorial.setText("HISTORIAL DE INSTRUMENTOS DE: "
                + cliente.getNombre() + " (" + cliente.getRut() + ")");


        int activas = 0;
        int invertido = 0;
        for (Instrumento i : historial) {
            if (!i.getEstado().equals(Validaciones.ConfigurarEstado.DEVUELTO.getDescripcion())) {
                activas++;
                invertido += i.calcularCostoRestauracion();
            }
        }

        lblTotalPiezas.setText("Total Piezas: " + historial.size());
        lblActivasTaller.setText("Activas en el taller: " + activas);
        lblTotalInvertido.setText("Total Invertido: $ " + String.format("%,d", invertido) + " CLP");

    }

    @FunctionalInterface
    private interface Accion {
        void run() throws Exception;
    }

    private void ejecutar(Label destino, Accion accion) {
        destino.setText("");
        try {
            accion.run();
        } catch (IllegalArgumentException e) {
            destino.setText(InstrumentoMapper.mensajeError(e));
        } catch (PersistenciaException e){
            destino.setText("error en los datos: "+ e.getMessage());
        }catch (Exception e) {
            destino.setText("Error de inesperado: " + e.getMessage());
        }
    }
}


