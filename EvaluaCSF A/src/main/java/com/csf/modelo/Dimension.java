package com.csf.modelo;

import java.util.List;

/** Dimensión de madurez de un control. Cada subclase define su propio máximo (polimorfismo). */
public abstract class Dimension {
    public abstract String nombre();

    /** Valor máximo que puede aportar esta dimensión al puntaje (la suma de las cuatro es 1.0). */
    public abstract double maximo();

    /** Comprueba que el nivel elegido pertenece a esta dimensión y no supera su máximo. */
    public void validar(NivelMadurez n) {
        if (n == null) throw new com.csf.util.ValidacionException("Elija un nivel de " + nombre());
        if (!nombre().equals(n.getDimension()) || n.getValor() > maximo() + 1e-9)
            throw new com.csf.util.ValidacionException("El nivel «" + n.getNombre() + "» no corresponde a la dimensión " + nombre());
    }

    public static List<Dimension> todas() {
        return List.of(new Proceso(), new Politica(), new Documentacion(), new Automatizacion());
    }

    public static final class Proceso extends Dimension {
        @Override public String nombre() { return "Proceso"; }
        @Override public double maximo() { return 0.5; }
    }

    public static final class Politica extends Dimension {
        @Override public String nombre() { return "Política"; }
        @Override public double maximo() { return 0.2; }
    }

    public static final class Documentacion extends Dimension {
        @Override public String nombre() { return "Documentación"; }
        @Override public double maximo() { return 0.2; }
    }

    public static final class Automatizacion extends Dimension {
        @Override public String nombre() { return "Automatización"; }
        @Override public double maximo() { return 0.1; }
    }
}
