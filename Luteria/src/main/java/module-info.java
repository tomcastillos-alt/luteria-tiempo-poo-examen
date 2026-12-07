module org.example.luteria {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens org.example.luteria.model.controller to javafx.fxml;
    opens org.example.luteria.model.model to javafx.base;

    exports org.example.luteria.model.application;
    exports org.example.luteria.model.controller;
    exports org.example.luteria.model.model;
}