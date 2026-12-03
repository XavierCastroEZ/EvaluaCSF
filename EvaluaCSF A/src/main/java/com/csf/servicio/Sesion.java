package com.csf.servicio;

import com.csf.modelo.Usuario;
import com.csf.util.NegocioException;

/** Estado de la sesión: usuario que inició sesión y evaluación activa. */
public final class Sesion {
    private static Usuario usuario;
    private static Integer evaluacionId;

    private Sesion() { }

    public static void iniciar(Usuario u) { usuario = u; evaluacionId = null; }

    public static void cerrar() { usuario = null; evaluacionId = null; }

    public static Usuario getUsuario() { return usuario; }

    public static Integer getEvaluacionId() { return evaluacionId; }

    public static void setEvaluacionId(Integer id) { evaluacionId = id; }

    /** Devuelve la evaluación activa o avisa al usuario cómo elegir una. */
    public static int evaluacionActiva() throws NegocioException {
        if (evaluacionId == null) throw new NegocioException("Primero elija una evaluación en la lista «Evaluación activa» (arriba) o cree una en el paso 1");
        return evaluacionId;
    }

    public static void exigirEvaluador() throws NegocioException {
        if (usuario == null || !usuario.getRol().puedeEvaluar())
            throw new NegocioException("Su rol (" + (usuario == null ? "sin sesión" : usuario.getRol()) + ") solo permite consultar. Pida acceso de Evaluador o Administrador");
    }

    public static void exigirAdministrador() throws NegocioException {
        if (usuario == null || !usuario.getRol().puedeAdministrar())
            throw new NegocioException("Esta acción es solo para administradores");
    }

    public static String nombreUsuario() { return usuario == null ? "" : usuario.getUsuario(); }
}
