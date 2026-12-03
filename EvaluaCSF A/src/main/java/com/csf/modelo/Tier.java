package com.csf.modelo;

/** Niveles (tiers) del NIST CSF 2.0 según el puntaje de madurez (0 a 1). */
public enum Tier {
    PARCIAL(1, "Parcial"), INFORMADO(2, "Informado sobre riesgos"), REPETIBLE(3, "Repetible"), ADAPTATIVO(4, "Adaptativo");

    private final int numero;
    private final String nombre;

    Tier(int numero, String nombre) { this.numero = numero; this.nombre = nombre; }

    public int getNumero() { return numero; }

    public String getNombre() { return nombre; }

    /** Mismas reglas de la plantilla: más de 0.8 = 4, más de 0.5 = 3, más de 0.2 = 2, si no, 1. */
    public static Tier desdePuntaje(double p) {
        if (p > 0.8) return ADAPTATIVO;
        if (p > 0.5) return REPETIBLE;
        if (p > 0.2) return INFORMADO;
        return PARCIAL;
    }

    public static Tier desdeNumero(int n) {
        for (Tier t : values()) if (t.numero == n) return t;
        throw new IllegalArgumentException("Nivel inválido: " + n);
    }

    @Override public String toString() { return numero + " - " + nombre; }
}
