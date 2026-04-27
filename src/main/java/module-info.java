module com.medicos.padron {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.medicos.padron to javafx.fxml;
    exports com.medicos.padron;
}