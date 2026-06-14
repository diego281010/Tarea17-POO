module com.example.mitienda {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.mitienda to javafx.fxml;
    exports com.example.mitienda;
}