package com.example.mitienda;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {
    private String loginAdmin = "admin";
    private String passwordAdmin = "1234";
    private String loginVendedor = "vendedor";
    private String passwordVendedor = "1234";
    private String loginCajero = "cajero";
    private String passwordCajero = "1234";

    @FXML
    private TextField txtUsuario;

    public TextField getTxtUsuario() {
        return txtUsuario;
    }

    @FXML
    private TextField txtPassword;
    @FXML
    private Label lblInfo;

    @FXML
    private ComboBox<String> cbRol;

    @FXML
    public void initialize() {
        cbRol.getItems().addAll("-Seleccionar -", "Administrador", "Vendedor", "Cajero");
        cbRol.getSelectionModel().selectFirst();
    }


    @FXML
    void ingresar() {
        String usuario = txtUsuario.getText();
        String contrasena = txtPassword.getText().trim();
        String fxmlDestino = "";

        if (usuario.equals(loginAdmin) && contrasena.equals(passwordAdmin)) {
            fxmlDestino = "Dashboard.fxml";
            Session.setRol("Administrador");
            lblInfo.setText("");
        } else if (usuario.equals(loginVendedor) && contrasena.equals(passwordVendedor)) {
            fxmlDestino = "Dashboard.fxml";
            Session.setRol("Vendedor");
            lblInfo.setText("");
        } else if (usuario.equals(loginCajero) && contrasena.equals(passwordCajero)) {
            fxmlDestino = "Dashboard.fxml";
            Session.setRol("Cajero");
            lblInfo.setText("");
        } else {
            lblInfo.setText("Contraseña o Usuario incorrecta, intenta nuevamente");
            txtUsuario.clear();
            txtPassword.clear();
            cbRol.getSelectionModel().selectFirst();
            return;
        }

        Session.setUsuario(txtUsuario.getText());

        cambioEscena(fxmlDestino);
    }

    private void cambioEscena(String fxml) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fxml));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) txtUsuario.getScene().getWindow();

            Scene  scene = new Scene(root, 1280, 720);

            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            lblInfo.setText("Error al cargar la pantalla: " + fxml);
            e.printStackTrace();
        }
    }

}
