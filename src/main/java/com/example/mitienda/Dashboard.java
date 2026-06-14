package com.example.mitienda;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;

import java.io.IOException;

public class Dashboard {
    @FXML
    private Label lblUsuario;
    @FXML
    private Label lblRol;
    @FXML
    private void initialize() {
        lblUsuario.setText(Session.getUsuario());
        lblRol.setText(Session.getRol());
    }

    @FXML
    private AnchorPane contenedorCentral;

    @FXML
    private void mostrarProductos() {
        cargarVista("Productos.fxml");
    }


    private void cargarVista(String archivo) {

        try {
            AnchorPane vista = FXMLLoader.load(getClass().getResource(archivo));

            contenedorCentral.getChildren().setAll(vista);

            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
