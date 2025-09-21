module com.mscfceddisiste.appdemo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.mscfceddisiste.appdemo to javafx.fxml;
    exports com.mscfceddisiste.appdemo;
    exports com.mscfceddisiste.appdemo.controller;
    opens com.mscfceddisiste.appdemo.controller to javafx.fxml;
}