package org.example.luteria.model.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import org.example.luteria.model.model.Cliente;
import org.example.luteria.model.model.Instrumento;

public class ResumenTecnicoController {

    @FXML
    private Button btnCerrarFicha;

    @FXML
    private Label lblCostoTotalRT;

    @FXML
    private Label lblEstadoRT;

    @FXML
    private Label lblNomCustodioRT;

    @FXML
    private Label lblTelRT;

    @FXML
    private TextArea txtFichaTecnica;

    private Instrumento instrumento;
    private Cliente cliente;

    public void setDatos(Instrumento instrumento, Cliente cliente){
        this.instrumento = instrumento;
        this.cliente = cliente;
        mostrarResumen();
    }

    private void mostrarResumen(){

        if (instrumento == null){
            return;
        }
        txtFichaTecnica.setText(instrumento.obtenerResumenTecnico());
        lblEstadoRT.setText(instrumento.getEstado());
        lblCostoTotalRT.setText(String.valueOf(instrumento.calcularCostoRestauracion()));
        lblNomCustodioRT.setText(cliente != null ? cliente.getNombre() : "sin cliente");
        lblTelRT.setText(cliente != null ? cliente.getTelefono() : "");
    }

    @FXML
    private void cerrar(){
        Stage stage = ((Stage) btnCerrarFicha.getScene().getWindow());
        stage.close();
    }
}
