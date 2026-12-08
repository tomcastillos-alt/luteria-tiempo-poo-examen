module org.example.luteria {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires java.sql;
    opens org.example.luteria.model.controller to javafx.fxml;
    opens org.example.luteria.model.model to javafx.base;

    opens org.example.luteria to javafx.fxml;
    exports org.example.luteria.model.application; /// Medianamente arreglado el error de export (no encuentra el paquete)
}