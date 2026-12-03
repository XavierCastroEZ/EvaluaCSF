package com.csf.dao;

import com.csf.modelo.NivelMadurez;
import com.csf.modelo.Opcion;
import com.csf.util.Db;
import com.csf.util.NegocioException;
import com.csf.util.Tabla;
import java.util.List;

/** Datos del catálogo NIST CSF 2.0 (funciones, categorías, controles y niveles de madurez). */
public class CatalogoDAO {
    private static final String ORDEN_DIMENSION =
        "CASE dimension WHEN N'Proceso' THEN 1 WHEN N'Política' THEN 2 WHEN N'Documentación' THEN 3 ELSE 4 END";

    private static NivelMadurez nivel(java.sql.ResultSet rs) throws java.sql.SQLException {
        return new NivelMadurez(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getString(4), rs.getString(5), rs.getDouble(6));
    }

    public List<NivelMadurez> niveles(String dimension) throws NegocioException {
        return Db.query("SELECT id,dimension,orden,nombre,descripcion,valor FROM NivelesMadurez WHERE dimension=? ORDER BY orden",
                CatalogoDAO::nivel, dimension);
    }

    public List<NivelMadurez> todosLosNiveles() throws NegocioException {
        return Db.query("SELECT id,dimension,orden,nombre,descripcion,valor FROM NivelesMadurez ORDER BY " + ORDEN_DIMENSION + ", orden",
                CatalogoDAO::nivel);
    }

    public List<Opcion> funciones() throws NegocioException {
        return Db.query("SELECT id,codigo,nombre FROM Funciones ORDER BY id", rs -> new Opcion(rs.getInt(1), rs.getString(2) + " - " + rs.getString(3)));
    }

    public List<Opcion> categorias(int idFuncion) throws NegocioException {
        return Db.query("SELECT id,codigo,nombre FROM Categorias WHERE funcion_id=? ORDER BY id",
                rs -> new Opcion(rs.getInt(1), rs.getString(2) + " - " + rs.getString(3)), idFuncion);
    }

    /** Tabla de niveles de madurez con su descripción y sus puntos (valor × 100). */
    public Tabla nivelesMadurez() throws NegocioException {
        return Db.tabla("SELECT dimension, nombre, descripcion, CAST(ROUND(valor*100,0) AS INT) AS puntos FROM NivelesMadurez ORDER BY "
                + ORDEN_DIMENSION + ", orden");
    }

    public Tabla tiers() throws NegocioException {
        return Db.tabla("SELECT numero, nombre, definicion, amarillo, verde FROM TiersCsf ORDER BY numero");
    }
}
