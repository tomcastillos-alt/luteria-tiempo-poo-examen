module org.example.luteria {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

<<<<<<< HEAD
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires java.sql;
=======
    opens org.example.luteria.model.controller to javafx.fxml;
    opens org.example.luteria.model.model to javafx.base;
>>>>>>> origin/tom-new2

    exports org.example.luteria.model.application;
    exports org.example.luteria.model.controller;
    exports org.example.luteria.model.model;
}