module org.example.luteria {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;


    opens org.example.luteria.model.controller to javafx.fxml;
    opens org.example.luteria.model.model to javafx.base;

    opens org.example.luteria to javafx.fxml;
    exports org.example.luteria.model.application; /// Medianamente arreglado el error de export (no encuentra el paquete)
}