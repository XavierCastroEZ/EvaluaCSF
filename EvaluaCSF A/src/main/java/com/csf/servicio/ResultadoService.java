package com.csf.servicio;

import com.csf.dao.CatalogoDAO;
import com.csf.dao.ResultadoDAO;
import com.csf.modelo.Dimension;
import com.csf.modelo.NivelMadurez;
import com.csf.modelo.ResultadoControl;
import com.csf.modelo.Tier;
import com.csf.util.NegocioException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Evaluación de controles: valida los niveles de cada dimensión y calcula el puntaje con las reglas de la plantilla. */
public class ResultadoService {
    private final ResultadoDAO resultadoDAO = new ResultadoDAO();
    private final CatalogoDAO catalogoDAO = new CatalogoDAO();
    private Map<Integer, NivelMadurez> nivelesPorId;

    private Map<Integer, NivelMadurez> niveles() throws NegocioException {
        if (nivelesPorId == null) {
            nivelesPorId = new HashMap<>();
            for (NivelMadurez n : catalogoDAO.todosLosNiveles()) nivelesPorId.put(n.getIdNivel(), n);
        }
        return nivelesPorId;
    }

    /** Puntaje de un control = proceso + política + documentación + automatización (máximo 1.0). */
    public double puntaje(NivelMadurez proceso, NivelMadurez politica, NivelMadurez documentacion, NivelMadurez automatizacion) {
        return proceso.getValor() + politica.getValor() + documentacion.getValor() + automatizacion.getValor();
    }

    public Tier nivel(double puntaje) { return Tier.desdePuntaje(puntaje); }

    public void guardarEvaluacion(ResultadoControl r) throws NegocioException {
        Sesion.exigirEvaluador();
        r.validarEvaluacion();
        List<Dimension> dims = Dimension.todas();
        Map<Integer, NivelMadurez> n = niveles();
        dims.get(0).validar(n.get(r.getIdProceso()));
        dims.get(1).validar(n.get(r.getIdPolitica()));
        dims.get(2).validar(n.get(r.getIdDocumentacion()));
        dims.get(3).validar(n.get(r.getIdAutomatizacion()));
        resultadoDAO.guardarEvaluacion(r, Sesion.nombreUsuario());
    }

    public void guardarPlan(ResultadoControl r) throws NegocioException {
        Sesion.exigirEvaluador();
        resultadoDAO.guardarPlan(r, Sesion.nombreUsuario());
    }

    public ResultadoDAO dao() { return resultadoDAO; }
}
