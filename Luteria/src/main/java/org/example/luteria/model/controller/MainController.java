package org.example.luteria.model.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

public class MainController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }










    public void mensaje(String mensaje, boolean esError){
        ///lblMensaje.setText(mensaje == null ? "" : mensaje);
        ///lblMensaje.setTextFill(esError ? Color.RED : Color.GREEN);
        ///lblMensaje.setVisible(mensaje != null && ! mensaje.isEmpty());
    }
}
