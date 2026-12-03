package com.csf.modelo;

/** Roles del sistema y sus permisos. */
public enum Rol {
    ADMINISTRADOR("Administrador"), EVALUADOR("Evaluador"), LECTOR("Lector");

    private final String nombre;

    Rol(String nombre) { this.nombre = nombre; }

    public String getNombre() { return nombre; }

    public boolean puedeEvaluar() { return this != LECTOR; }

    public boolean puedeAdministrar() { return this == ADMINISTRADOR; }

    public static Rol desdeNombre(String n) {
        for (Rol r : values()) if (r.nombre.equalsIgnoreCase(n)) return r;
        throw new IllegalArgumentException("Rol desconocido: " + n);
    }

    @Override public String toString() { return nombre; }
}
