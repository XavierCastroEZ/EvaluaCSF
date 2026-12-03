package com.csf.modelo;

import com.csf.util.ValidacionException;

public class Usuario {
    private int idUsuario;
    private String usuario;
    private String nombre;
    private Rol rol;
    private boolean activo;

    public Usuario() {
    }

    public Usuario(int idUsuario, String usuario, String nombre, Rol rol, boolean activo) {
        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.nombre = nombre;
        this.rol = rol;
        this.activo = activo;
    }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public void validar() {
        if (usuario == null || !usuario.matches("[A-Za-z0-9._-]{3,30}"))
            throw new ValidacionException("El usuario debe tener de 3 a 30 caracteres (letras, números, punto, guion)");
        if (nombre == null || nombre.isBlank()) throw new ValidacionException("El nombre completo es obligatorio");
        if (rol == null) throw new ValidacionException("Elija un rol");
    }
}
