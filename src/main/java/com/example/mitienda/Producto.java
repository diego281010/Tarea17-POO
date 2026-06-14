package com.example.mitienda;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    private String categoria;
    private String estado;

    public Producto() { }

    public Producto(String codigo, String nombre, double precio, int stock, String categoria, String estado) throws Exception {
        setCodigo(codigo);
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
        setCategoria(categoria);
        setEstado(estado);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) throws Exception {
        if (codigo == null) {
            throw new Exception("Código nulo");
        }
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws Exception {
        if (nombre == null) {
            throw new Exception("Nombre nulo");
        }
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) throws Exception {
        if (precio <= 0) {
            throw new Exception("Precio negativo o 0");
        }
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) throws Exception {
        if (stock <= 0) {
            throw new Exception("Stock negativo o 0");
        }
        this.stock = stock;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) throws Exception {
        if (categoria == null) {
            throw new Exception("Categoría no seleccionada");
        }
        this.categoria = categoria;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) throws Exception {
        if (estado == null) {
            throw new Exception("Estado no seleccionado");
        }
        this.estado = estado;
    }
}
