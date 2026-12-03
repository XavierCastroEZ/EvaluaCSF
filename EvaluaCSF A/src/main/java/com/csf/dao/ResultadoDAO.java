package com.csf.dao;

import com.csf.modelo.ResultadoControl;
import com.csf.util.Db;
import com.csf.util.NegocioException;
import com.csf.util.Tabla;

/** Resultados de cada control dentro de una evaluación. */
public class ResultadoDAO {

    /** Lista de controles para la pantalla Evaluar, con filtros por función, categoría y avance. */
    public Tabla listar(int idEvaluacion, Integer idFuncion, Integer idCategoria, String vista) throws NegocioException {
        StringBuilder sql = new StringBuilder("SELECT pc.resultado_id AS id, pc.codigo, pc.descripcion AS control, pc.puntaje, pc.tier, pc.prioridad, pc.evaluado "
            + "FROM vw_PuntajeControl pc WHERE pc.evaluacion_id=?");
        java.util.List<Object> p = new java.util.ArrayList<>();
        p.add(idEvaluacion);
        if (idFuncion != null) { sql.append(" AND pc.funcion_id=?"); p.add(idFuncion); }
        if (idCategoria != null) { sql.append(" AND pc.categoria_id=?"); p.add(idCategoria); }
        if ("Pendientes".equals(vista)) sql.append(" AND pc.evaluado=0");
        if ("Evaluados".equals(vista)) sql.append(" AND pc.evaluado=1");
        sql.append(" ORDER BY pc.control_id");
        return Db.tabla(sql.toString(), p.toArray());
    }

    public ResultadoControl cargar(int idResultado) throws NegocioException {
        var lista = Db.query("SELECT r.id,r.evaluacion_id,r.control_id,c.codigo,c.descripcion,r.proceso_id,r.politica_id,r.documentacion_id,r.automatizacion_id,"
            + "r.prioridad,r.servicio,r.responsable,r.accion,r.notas,r.evaluado FROM ResultadosControl r INNER JOIN Controles c ON c.id=r.control_id WHERE r.id=?", rs -> {
                ResultadoControl r = new ResultadoControl();
                r.setIdResultado(rs.getInt(1)); r.setIdEvaluacion(rs.getInt(2)); r.setIdControl(rs.getInt(3));
                r.setCodigo(rs.getString(4)); r.setDescripcion(rs.getString(5));
                r.setIdProceso(rs.getInt(6)); r.setIdPolitica(rs.getInt(7)); r.setIdDocumentacion(rs.getInt(8)); r.setIdAutomatizacion(rs.getInt(9));
                r.setPrioridad(rs.getInt(10)); r.setServicio(rs.getString(11)); r.setResponsable(rs.getString(12));
                r.setAccion(rs.getString(13)); r.setNotas(rs.getString(14)); r.setEvaluado(rs.getBoolean(15));
                return r;
            }, idResultado);
        if (lista.isEmpty()) throw new NegocioException("El control no existe");
        ResultadoControl r = lista.get(0);
        Db.query("SELECT indice,monto FROM PresupuestoControl WHERE resultado_id=?", rs -> { r.getPresupuesto()[rs.getInt(1) - 1] = rs.getDouble(2); return 1; }, idResultado);
        Db.query("SELECT indice,texto FROM PlanesAccion WHERE resultado_id=?", rs -> { r.getPlan()[rs.getInt(1) - 1] = rs.getString(2); return 1; }, idResultado);
        return r;
    }

    private void exigirEnCurso(java.sql.Connection c, int idResultado) throws java.sql.SQLException, NegocioException {
        var e = Db.query(c, "SELECT e.estado FROM ResultadosControl r INNER JOIN Evaluaciones e ON e.id=r.evaluacion_id WHERE r.id=?", rs -> rs.getString(1), idResultado);
        if (e.isEmpty()) throw new NegocioException("El control no existe");
        if (!"En curso".equals(e.get(0))) throw new NegocioException("La evaluación está cerrada y no se puede modificar. Pida a un administrador que la reabra.");
    }

    /** Guarda la evaluación de un control (niveles, prioridad, responsable, acción y notas). */
    public void guardarEvaluacion(ResultadoControl r, String usuario) throws NegocioException {
        r.validarEvaluacion();
        Db.tx(c -> {
            exigirEnCurso(c, r.getIdResultado());
            Db.exec(c, "UPDATE ResultadosControl SET proceso_id=?,politica_id=?,documentacion_id=?,automatizacion_id=?,prioridad=?,servicio=?,"
                + "responsable=?,accion=?,notas=?,evaluado=1,modificado_por=?,fecha_mod=SYSDATETIME() WHERE id=?",
                r.getIdProceso(), r.getIdPolitica(), r.getIdDocumentacion(), r.getIdAutomatizacion(), r.getPrioridad(), r.getServicio(),
                r.getResponsable(), r.getAccion(), r.getNotas(), usuario, r.getIdResultado());
        });
    }

    /** Guarda presupuesto (5 años) y plan de acción (5 períodos) en una sola transacción. */
    public void guardarPlan(ResultadoControl r, String usuario) throws NegocioException {
        r.validarPlan();
        Db.tx(c -> {
            exigirEnCurso(c, r.getIdResultado());
            for (int i = 0; i < 5; i++) {
                Db.exec(c, "MERGE PresupuestoControl AS t USING (SELECT ? AS r, ? AS i) AS x ON t.resultado_id=x.r AND t.indice=x.i "
                    + "WHEN MATCHED THEN UPDATE SET monto=? WHEN NOT MATCHED THEN INSERT(resultado_id,indice,monto) VALUES(x.r,x.i,?);",
                    r.getIdResultado(), i + 1, r.getPresupuesto()[i], r.getPresupuesto()[i]);
                String texto = r.getPlan()[i] == null ? "" : r.getPlan()[i].trim();
                if (texto.isEmpty()) {
                    Db.exec(c, "DELETE FROM PlanesAccion WHERE resultado_id=? AND indice=?", r.getIdResultado(), i + 1);
                } else {
                    Db.exec(c, "MERGE PlanesAccion AS t USING (SELECT ? AS r, ? AS i) AS x ON t.resultado_id=x.r AND t.indice=x.i "
                        + "WHEN MATCHED THEN UPDATE SET texto=? WHEN NOT MATCHED THEN INSERT(resultado_id,indice,texto) VALUES(x.r,x.i,?);",
                        r.getIdResultado(), i + 1, texto, texto);
                }
            }
            Db.exec(c, "UPDATE ResultadosControl SET modificado_por=?,fecha_mod=SYSDATETIME() WHERE id=?", usuario, r.getIdResultado());
        });
    }
}
