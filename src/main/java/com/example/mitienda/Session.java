package com.example.mitienda;

public class Session {
    private static String usuario;
    private static String rol;

    public static String getUsuario() {
        return usuario;
    }

    public static void setUsuario(String usuario) {
        Session.usuario = usuario;
    }

    public static String getRol() {
        return rol;
    }

    public static void setRol(String rol) {
        Session.rol = rol;
    }
}
