package com.csf.dao;

import com.csf.modelo.Evaluacion;
import com.csf.util.Db;
import com.csf.util.NegocioException;
import java.time.LocalDate;

public class EvaluacionDAO extends BaseDAO<Evaluacion> {
    @Override protected String tabla() { return "Evaluaciones"; }

    @Override protected Db.Mapper<Evaluacion> mapper() {
        return rs -> new Evaluacion(rs.getInt("id"), rs.getString("nombre"), rs.getString("organizacion"), rs.getString("responsable"),
                rs.getDate("fecha").toLocalDate(), rs.getInt("anio_inicio"), rs.getInt("tier_objetivo"), rs.getString("estado"), rs.getString("notas"));
    }

    /** Crea la evaluación y sus 106 resultados en una sola transacción (procedimiento almacenado). */
    public int crear(Evaluacion e, int idUsuario, String usuario) throws NegocioException {
        e.validar();
        return Db.callId("sp_CrearEvaluacion", e.getNombre(), e.getOrganizacion(), e.getResponsable(), java.sql.Date.valueOf(e.getFecha()),
                e.getAnioInicio(), e.getTierObjetivo(), e.getNotas(), idUsuario, usuario);
    }

    @Override public void insertar(Evaluacion e) throws NegocioException {
        throw new NegocioException("Use la creación con usuario");
    }

    @Override public void actualizar(Evaluacion e) throws NegocioException {
        e.validar();
        int n = Db.exec("UPDATE Evaluaciones SET nombre=?,organizacion=?,responsable=?,fecha=?,anio_inicio=?,tier_objetivo=?,notas=? WHERE id=? AND estado=N'En curso'",
                e.getNombre(), e.getOrganizacion(), e.getResponsable(), java.sql.Date.valueOf(e.getFecha()), e.getAnioInicio(), e.getTierObjetivo(), e.getNotas(), e.getIdEvaluacion());
        if (n == 0) throw new NegocioException("Solo se pueden modificar evaluaciones que estén En curso");
    }

    public int clonar(int origen, String nombre, LocalDate fecha, int anioInicio, int idUsuario, String usuario) throws NegocioException {
        return Db.callId("sp_ClonarEvaluacion", origen, nombre, java.sql.Date.valueOf(fecha), anioInicio, idUsuario, usuario);
    }

    public void cerrar(int id, String usuario) throws NegocioException { Db.call("sp_CerrarEvaluacion", id, usuario); }

    public void reabrir(int id, String usuario) throws NegocioException { Db.call("sp_ReabrirEvaluacion", id, usuario); }

    /** Elimina la evaluación; primero marca el usuario para que la bitácora sepa quién la borró. */
    public void eliminar(int id, String usuario) throws NegocioException {
        Db.tx(c -> {
            Db.exec(c, "UPDATE Evaluaciones SET modificado_por=? WHERE id=?", usuario, id);
            if (Db.exec(c, "DELETE FROM Evaluaciones WHERE id=?", id) == 0) throw new NegocioException("La evaluación no existe");
        });
    }
}
