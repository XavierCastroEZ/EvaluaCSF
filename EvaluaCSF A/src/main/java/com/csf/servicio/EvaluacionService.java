package com.csf.servicio;

import com.csf.dao.ConsultaDAO;
import com.csf.dao.EvaluacionDAO;
import com.csf.modelo.Evaluacion;
import com.csf.util.NegocioException;
import java.time.LocalDate;

/** Reglas de negocio de las evaluaciones: crear, clonar, cerrar, reabrir y eliminar. */
public class EvaluacionService {
    private final EvaluacionDAO evaluacionDAO = new EvaluacionDAO();
    private final ConsultaDAO consultaDAO = new ConsultaDAO();

    public int crear(Evaluacion e) throws NegocioException {
        Sesion.exigirEvaluador();
        return evaluacionDAO.crear(e, Sesion.getUsuario().getIdUsuario(), Sesion.nombreUsuario());
    }

    public void actualizar(Evaluacion e) throws NegocioException {
        Sesion.exigirEvaluador();
        evaluacionDAO.actualizar(e);
    }

    /** Copia una evaluación completa para medir el progreso del siguiente período. */
    public int clonar(int origen, String nombre, LocalDate fecha, int anioInicio) throws NegocioException {
        Sesion.exigirEvaluador();
        if (nombre == null || nombre.isBlank()) throw new NegocioException("Escriba el nombre de la nueva evaluación");
        return evaluacionDAO.clonar(origen, nombre.trim(), fecha, anioInicio, Sesion.getUsuario().getIdUsuario(), Sesion.nombreUsuario());
    }

    public void cerrar(int id) throws NegocioException {
        Sesion.exigirEvaluador();
        evaluacionDAO.cerrar(id, Sesion.nombreUsuario());
    }

    public void reabrir(int id) throws NegocioException {
        Sesion.exigirAdministrador();
        evaluacionDAO.reabrir(id, Sesion.nombreUsuario());
    }

    public void eliminar(int id) throws NegocioException {
        Sesion.exigirAdministrador();
        evaluacionDAO.eliminar(id, Sesion.nombreUsuario());
        if (Sesion.getEvaluacionId() != null && Sesion.getEvaluacionId() == id) Sesion.setEvaluacionId(null);
    }

    public Evaluacion obtener(int id) throws NegocioException {
        return evaluacionDAO.buscar(id).orElseThrow(() -> new NegocioException("La evaluación no existe"));
    }

    public ConsultaDAO consultas() { return consultaDAO; }
}
