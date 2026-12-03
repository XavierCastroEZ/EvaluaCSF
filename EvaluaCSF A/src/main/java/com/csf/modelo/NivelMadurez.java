package com.csf.modelo;

public class NivelMadurez {
    private int idNivel;
    private String dimension;
    private int orden;
    private String nombre;
    private String descripcion;
    private double valor;

    public NivelMadurez() {
    }

    public NivelMadurez(int idNivel, String dimension, int orden, String nombre, String descripcion, double valor) {
        this.idNivel = idNivel;
        this.dimension = dimension;
        this.orden = orden;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.valor = valor;
    }

    public int getIdNivel() { return idNivel; }
    public void setIdNivel(int idNivel) { this.idNivel = idNivel; }
    public String getDimension() { return dimension; }
    public void setDimension(String dimension) { this.dimension = dimension; }
    public int getOrden() { return orden; }
    public void setOrden(int orden) { this.orden = orden; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    /** Puntos del nivel según la tabla de madurez (valor × 100). */
    public int getPuntos() { return (int) Math.round(valor * 100); }

    /** Lo que se ve en el campo de la lista desplegable. */
    @Override public String toString() { return nombre + " (" + getPuntos() + " pts)"; }
}
