package com.csf.util;

import com.csf.conexion.ConexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Utilidades JDBC: consultas parametrizadas, transacciones y llamadas a procedimientos almacenados. */
public final class Db {
    private Db() { }

    public interface Mapper<R> { R map(ResultSet rs) throws SQLException; }
    public interface Tx { void run(Connection c) throws SQLException, NegocioException; }

    /** Asigna un parámetro; los valores nulos se envían como NULL de texto (válido para cualquier columna). */
    public static void set(PreparedStatement ps, int indice, Object valor) throws SQLException {
        if (valor == null) ps.setNull(indice, Types.NVARCHAR);
        else ps.setObject(indice, valor);
    }

    public static void bind(PreparedStatement ps, Object... p) throws SQLException {
        for (int i = 0; i < p.length; i++) set(ps, i + 1, p[i]);
    }

    // ---------- con una conexión existente (dentro de una transacción) ----------
    public static <R> List<R> query(Connection c, String sql, Mapper<R> m, Object... p) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            bind(ps, p);
            try (ResultSet rs = ps.executeQuery()) {
                List<R> out = new ArrayList<>();
                while (rs.next()) out.add(m.map(rs));
                return out;
            }
        }
    }

    public static int exec(Connection c, String sql, Object... p) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            bind(ps, p);
            return ps.executeUpdate();
        }
    }

    public static int insertId(Connection c, String sql, Object... p) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            bind(ps, p);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                k.next();
                return k.getInt(1);
            }
        }
    }

    // ---------- con conexión propia (autocommit) ----------
    public static <R> List<R> query(String sql, Mapper<R> m, Object... p) throws NegocioException {
        try (Connection c = ConexionDB.getConexion()) {
            return query(c, sql, m, p);
        } catch (SQLException e) { throw error(e); }
    }

    public static int exec(String sql, Object... p) throws NegocioException {
        try (Connection c = ConexionDB.getConexion()) {
            return exec(c, sql, p);
        } catch (SQLException e) { throw error(e); }
    }

    /** Ejecuta un bloque en una transacción: commit si todo sale bien y rollback si algo falla. */
    public static void tx(Tx t) throws NegocioException {
        try (Connection c = ConexionDB.getConexion()) {
            c.setAutoCommit(false);
            try {
                t.run(c);
                c.commit();
            } catch (SQLException | NegocioException e) {
                c.rollback();
                if (e instanceof NegocioException n) throw n;
                throw error((SQLException) e);
            } catch (RuntimeException e) {
                c.rollback();
                throw e;
            }
        } catch (SQLException e) { throw error(e); }
    }

    /** Llama a un procedimiento almacenado: call("sp_X", a, b). */
    public static void call(String proc, Object... p) throws NegocioException {
        try (Connection c = ConexionDB.getConexion()) {
            call(c, proc, p);
        } catch (SQLException e) { throw error(e); }
    }

    public static void call(Connection c, String proc, Object... p) throws SQLException {
        try (CallableStatement cs = c.prepareCall(llamada(proc, p.length))) {
            for (int i = 0; i < p.length; i++) set(cs, i + 1, p[i]);
            cs.execute();
        }
    }

    /** Llama a un procedimiento que devuelve un número (por ejemplo, el id creado). */
    public static int callId(String proc, Object... p) throws NegocioException {
        try (Connection c = ConexionDB.getConexion(); CallableStatement cs = c.prepareCall(llamada(proc, p.length))) {
            for (int i = 0; i < p.length; i++) set(cs, i + 1, p[i]);
            boolean hayResultado = cs.execute();
            while (!hayResultado && cs.getUpdateCount() != -1) hayResultado = cs.getMoreResults();
            try (ResultSet rs = cs.getResultSet()) {
                rs.next();
                return rs.getInt(1);
            }
        } catch (SQLException e) { throw error(e); }
    }

    private static String llamada(String proc, int n) {
        StringBuilder q = new StringBuilder("{call ").append(proc).append("(");
        for (int i = 0; i < n; i++) q.append(i == 0 ? "?" : ",?");
        return q.append(")}").toString();
    }

    /** Ejecuta una consulta o un EXEC y devuelve el resultado como tabla (columnas + filas). */
    public static Tabla tabla(String sql, Object... p) throws NegocioException {
        try (Connection c = ConexionDB.getConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            bind(ps, p);
            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData md = rs.getMetaData();
                int n = md.getColumnCount();
                String[] cols = new String[n];
                for (int i = 0; i < n; i++) cols[i] = md.getColumnLabel(i + 1);
                List<Object[]> filas = new ArrayList<>();
                while (rs.next()) {
                    Object[] r = new Object[n];
                    for (int i = 0; i < n; i++) r[i] = rs.getObject(i + 1);
                    filas.add(r);
                }
                return new Tabla(cols, filas);
            }
        } catch (SQLException e) { throw error(e); }
    }

    private static final Map<Integer, String> MENSAJES = Map.ofEntries(
        Map.entry(51010, "Ya existe una evaluación con ese nombre"),
        Map.entry(51011, "La evaluación de origen no existe"),
        Map.entry(51020, "La evaluación no existe"),
        Map.entry(51021, "La evaluación ya está cerrada"),
        Map.entry(51022, "Aún hay controles sin evaluar: evalúe los 106 controles antes de cerrar la evaluación"),
        Map.entry(51023, "La evaluación no está cerrada"));

    /** Traduce los errores de SQL Server a mensajes entendibles en español. */
    public static NegocioException error(SQLException e) {
        int code = e.getErrorCode();
        if (MENSAJES.containsKey(code)) return new NegocioException(MENSAJES.get(code));
        if (code == 50000) return new NegocioException(e.getMessage());
        if (code == 2627 || code == 2601) return new NegocioException("Registro duplicado: ya existe un dato con el mismo valor único (usuario, nombre o código)");
        if (code == 547) return new NegocioException("Dato inválido: viola una relación o una restricción (valor fuera de rango o referencia inexistente)");
        if (code == 515) return new NegocioException("Falta un dato obligatorio");
        if (code == 8152 || code == 2628) return new NegocioException("Un texto es demasiado largo para su campo");
        if (code == 245 || code == 8114 || code == 241) return new NegocioException("Un valor tiene un formato inválido");
        if (code == 4060) return new NegocioException("No se puede abrir la base de datos CsfEvaluaDB. ¿Ejecutó el script csf_evalua.sql?");
        if (code == 18456) return new NegocioException("Usuario o contraseña de SQL Server incorrectos");
        if (code == 208) return new NegocioException("Falta una tabla o vista. Vuelva a ejecutar el script csf_evalua.sql");
        String m = e.getMessage() == null ? "" : e.getMessage();
        if (m.startsWith("No se pudo conectar")) return new NegocioException(m);
        return new NegocioException("Error de base de datos (código " + code + "): " + m);
    }
}
