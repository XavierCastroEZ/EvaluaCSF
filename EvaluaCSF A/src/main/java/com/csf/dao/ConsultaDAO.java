package com.csf.dao;

import com.csf.util.Db;
import com.csf.util.NegocioException;
import com.csf.util.Tabla;

/** Consultas de resumen (INNER/LEFT JOIN, GROUP BY, agregaciones, vistas y procedimientos). */
public class ConsultaDAO {

    public Tabla evaluaciones() throws NegocioException {
        return Db.tabla("SELECT e.id, e.nombre, e.organizacion, e.responsable, e.fecha, e.anio_inicio, e.tier_objetivo AS objetivo, e.estado, "
            + "ISNULL(v.avance,0) AS avance FROM Evaluaciones e LEFT JOIN vw_ResumenEvaluacion v ON v.evaluacion_id=e.id ORDER BY e.id DESC");
    }

    /** Puntaje y nivel por función, con el presupuesto total de cada una. */
    public Tabla resumenFunciones(int idEvaluacion) throws NegocioException {
        return Db.tabla("SELECT f.codigo, f.nombre, pf.puntaje, pf.tier, ISNULL(pr.total,0) AS presupuesto "
            + "FROM Funciones f LEFT JOIN vw_PuntajeFuncion pf ON pf.funcion_id=f.id AND pf.evaluacion_id=? "
            + "LEFT JOIN (SELECT ca.funcion_id, SUM(p.monto) AS total FROM vw_PresupuestoCategoria p INNER JOIN Categorias ca ON ca.id=p.categoria_id "
            + "WHERE p.evaluacion_id=? GROUP BY ca.funcion_id) pr ON pr.funcion_id=f.id ORDER BY f.id", idEvaluacion, idEvaluacion);
    }

    public Tabla resumenCategorias(int idEvaluacion) throws NegocioException {
        return Db.tabla("SELECT ca.codigo, ca.nombre, pc.puntaje, pc.tier, pc.evaluados, pc.controles "
            + "FROM Categorias ca LEFT JOIN vw_PuntajeCategoria pc ON pc.categoria_id=ca.id AND pc.evaluacion_id=? ORDER BY ca.id", idEvaluacion);
    }

    /** Fila única: puntaje global, nivel global (promedio de funciones), avance y objetivo. */
    public Object[] global(int idEvaluacion) throws NegocioException {
        var l = Db.query("SELECT ISNULL(puntaje_global,0), ISNULL(tier_global,1), ISNULL(avance,0), tier_objetivo, ISNULL(evaluados,0), ISNULL(controles,0) "
            + "FROM vw_ResumenEvaluacion WHERE evaluacion_id=?",
            rs -> new Object[]{rs.getDouble(1), rs.getDouble(2), rs.getDouble(3), rs.getInt(4), rs.getInt(5), rs.getInt(6)}, idEvaluacion);
        if (l.isEmpty()) throw new NegocioException("La evaluación no existe");
        return l.get(0);
    }

    public Tabla brechas(int idEvaluacion, boolean soloBrechas) throws NegocioException {
        return Db.tabla("EXEC sp_Brechas ?, ?", idEvaluacion, soloBrechas);
    }

    public Tabla comparar(int a, int b) throws NegocioException {
        return Db.tabla("EXEC sp_CompararEvaluaciones ?, ?", a, b);
    }

    /** Presupuesto por categoría y año (las columnas de año las arma el servicio con el año inicial). */
    public Tabla presupuesto(int idEvaluacion) throws NegocioException {
        return Db.tabla("SELECT f.codigo AS funcion, ca.codigo AS categoria, "
            + "ISNULL(SUM(CASE WHEN p.indice=1 THEN p.monto END),0) AS a1, ISNULL(SUM(CASE WHEN p.indice=2 THEN p.monto END),0) AS a2, "
            + "ISNULL(SUM(CASE WHEN p.indice=3 THEN p.monto END),0) AS a3, ISNULL(SUM(CASE WHEN p.indice=4 THEN p.monto END),0) AS a4, "
            + "ISNULL(SUM(CASE WHEN p.indice=5 THEN p.monto END),0) AS a5, ISNULL(SUM(p.monto),0) AS total "
            + "FROM Categorias ca INNER JOIN Funciones f ON f.id=ca.funcion_id "
            + "LEFT JOIN vw_PresupuestoCategoria p ON p.categoria_id=ca.id AND p.evaluacion_id=? "
            + "GROUP BY f.id, f.codigo, ca.id, ca.codigo ORDER BY ca.id", idEvaluacion);
    }

    /** Detalle de los controles para el informe PDF: función, código, descripción, niveles elegidos y puntaje. */
    public Tabla detalleInforme(int idEvaluacion) throws NegocioException {
        return Db.tabla("SELECT pc.funcion_codigo AS funcion, pc.codigo, pc.descripcion AS control, np.nombre AS proceso, npo.nombre AS politica, "
            + "nd.nombre AS documentacion, na.nombre AS automatizacion, pc.puntaje "
            + "FROM vw_PuntajeControl pc INNER JOIN ResultadosControl r ON r.id=pc.resultado_id "
            + "INNER JOIN NivelesMadurez np ON np.id=r.proceso_id INNER JOIN NivelesMadurez npo ON npo.id=r.politica_id "
            + "INNER JOIN NivelesMadurez nd ON nd.id=r.documentacion_id INNER JOIN NivelesMadurez na ON na.id=r.automatizacion_id "
            + "WHERE pc.evaluacion_id=? ORDER BY pc.control_id", idEvaluacion);
    }

    public Tabla usuarios() throws NegocioException {
        return Db.tabla("SELECT id, usuario, nombre, rol, activo FROM Usuarios ORDER BY id");
    }

    public Tabla bitacora() throws NegocioException {
        return Db.tabla("SELECT TOP 500 id, fecha, usuario, tabla, operacion, detalle FROM Auditoria ORDER BY id DESC");
    }

    public java.util.List<com.csf.modelo.Opcion> opcionesEvaluaciones() throws NegocioException {
        return Db.query("SELECT id,nombre,estado FROM Evaluaciones ORDER BY id DESC",
            rs -> new com.csf.modelo.Opcion(rs.getInt(1), rs.getString(2) + " (" + rs.getString(3) + ")"));
    }

    public int anioInicio(int idEvaluacion) throws NegocioException {
        return Db.query("SELECT anio_inicio FROM Evaluaciones WHERE id=?", rs -> rs.getInt(1), idEvaluacion).stream().findFirst().orElse(2024);
    }
}
