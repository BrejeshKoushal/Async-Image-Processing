module org.main.imageprocessing {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.desktop;
    requires static lombok;
    requires javafx.swing;

    opens org.main.imageprocessing to javafx.fxml;
    exports org.main.imageprocessing;
    exports org.main.imageprocessing.image;
}