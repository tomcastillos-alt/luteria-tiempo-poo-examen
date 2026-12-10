package org.example.luteria.model.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.luteria.model.utils.Paths;

import java.io.IOException;
import java.util.Objects;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(Paths.MAIN_VIEW));
        Scene scene = new Scene(fxmlLoader.load());
        String css = Objects.requireNonNull(getClass().getResource("/org/example/luteria/estilos.css")).toExternalForm();
        scene.getStylesheets().add(css);
        stage.setTitle("Luteria Tiempo - Sistema de Gestion de Reparacion"); /// Nombre tentativo
        stage.setScene(scene);
        stage.show();
    }
}