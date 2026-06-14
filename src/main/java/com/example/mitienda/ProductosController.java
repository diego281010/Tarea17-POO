package com.example.mitienda;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ProductosController {

    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtNombreProducto;
    @FXML
    private TextField txtPrecioProducto;
    @FXML
    private TextField txtStockProducto;
    @FXML
    private TextField txtBuscar;
    @FXML
    private ComboBox<String> cbEstado;
    @FXML
    private ComboBox<String> cbCategoria;
    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private TableColumn<Producto, String> colCodigo;
    @FXML
    private TableColumn<Producto, String> colNombre;
    @FXML
    private TableColumn<Producto, Integer> colStock;
    @FXML
    private TableColumn<Producto, String> colCategoria;
    @FXML
    private TableColumn<Producto, Double> colPrecio;
    @FXML
    private TableColumn<Producto, String> colEstado;

    private ObservableList<Producto> productos = FXCollections.observableArrayList();

    @FXML
    private Label lblUsuario;
    @FXML
    private Label lblRol;
    @FXML
    public void initialize() {
        lblUsuario.setText(Session.getUsuario());
        lblRol.setText(Session.getRol());
        cbCategoria.getItems().addAll("Seleccione una categoría -", "Calzado", "Ropa", "Accesorios");
        cbCategoria.getSelectionModel().selectFirst();
        cbEstado.getItems().addAll("Seleccione un estado", "Activo", "Inactivo");
        cbEstado.getSelectionModel().selectFirst();
        txtBuscar.clear();

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        tablaProductos.getSelectionModel().selectedItemProperty().addListener((obs, viejo, nuevo) -> {
            if (nuevo != null) {
                txtCodigo.setText(nuevo.getCodigo());
                txtNombreProducto.setText(nuevo.getNombre());
                txtPrecioProducto.setText(String.valueOf(nuevo.getPrecio()));
                txtStockProducto.setText(String.valueOf(nuevo.getStock()));
                cbCategoria.setValue(nuevo.getCategoria());
                cbEstado.setValue(nuevo.getEstado());
            }
        });

        tablaProductos.setItems(productos);

    }

    @FXML
    private void buscar() {
        String texto = txtBuscar.getText().toLowerCase();

        FilteredList<Producto> filtro = new FilteredList<>(productos, p-> true);

        filtro.setPredicate(producto -> {
            if (texto.isEmpty()) {
                return true;
            }

            return producto.getCodigo().toLowerCase().contains(texto)
                    || producto.getNombre().toLowerCase().contains(texto)
                    || producto.getCategoria().toLowerCase().contains(texto);
        });

        tablaProductos.setItems(filtro);
    }

    @FXML
    private void nuevo() {
        txtCodigo.clear();
        txtNombreProducto.clear();
        txtPrecioProducto.clear();
        txtStockProducto.clear();
        cbEstado.getSelectionModel().selectFirst();
        cbCategoria.getSelectionModel().selectFirst();
    }

    @FXML
    private void guardar() {
        String codigo = txtCodigo.getText();

        if (verificarCodigo(codigo)) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Ya existe un producto con ese código.");
            alert.showAndWait();
            return;
        }

        try {
            if (cbCategoria.getSelectionModel().getSelectedIndex() == 0) {
                throw new Exception("Categoría sin seleccionar.");
            }
            if (cbEstado.getSelectionModel().getSelectedIndex() == 0) {
                throw new Exception("Estado sin seleccionar.");
            }
            Producto producto = new Producto(
                    txtCodigo.getText(),
                    txtNombreProducto.getText(),
                    Double.parseDouble(txtPrecioProducto.getText()),
                    Integer.parseInt(txtStockProducto.getText()),
                    cbCategoria.getSelectionModel().getSelectedItem(),
                    cbEstado.getSelectionModel().getSelectedItem()
            );

            productos.add(producto);

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.showAndWait();

            return;
        }

        nuevo();
    }

    @FXML
    private void actualizar() throws Exception {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        try{
            if (cbCategoria.getSelectionModel().getSelectedIndex() == 0) {
                throw new Exception("Categoría sin seleccionar.");
            }
            if (cbEstado.getSelectionModel().getSelectedIndex() == 0) {
                throw new Exception("Estado sin seleccionar.");
            }
            if (seleccionado != null) {
                seleccionado.setCodigo(txtCodigo.getText());
                seleccionado.setNombre(txtNombreProducto.getText());
                seleccionado.setPrecio(Double.parseDouble(txtPrecioProducto.getText()));
                seleccionado.setStock(Integer.parseInt(txtStockProducto.getText()));
                seleccionado.setCategoria(cbCategoria.getSelectionModel().getSelectedItem());
                seleccionado.setEstado(cbEstado.getSelectionModel().getSelectedItem());

                tablaProductos.refresh();
            }

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.showAndWait();

            return;
        }

    }

    @FXML
    private void eliminar() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {
            productos.remove(seleccionado);
        }
    }

    @FXML
    private void limpiar() {
        txtCodigo.clear();
        txtPrecioProducto.clear();
        txtNombreProducto.clear();
        txtStockProducto.clear();
        cbEstado.getSelectionModel().selectFirst();
        cbCategoria.getSelectionModel().selectFirst();
        txtBuscar.clear();
        tablaProductos.setItems(productos);
    }

    private boolean verificarCodigo(String codigo) {
        for (Producto producto : productos) {
            if (producto.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }

        return false;
    }
}
