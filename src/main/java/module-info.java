module com.example.gestionchalet {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    //requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.sql;
    requires annotations;

    opens com.example.gestionchalet to javafx.fxml;
    exports com.example.gestionchalet;
    exports com.example.gestionchalet.controller;
    opens com.example.gestionchalet.controller to javafx.fxml;
}