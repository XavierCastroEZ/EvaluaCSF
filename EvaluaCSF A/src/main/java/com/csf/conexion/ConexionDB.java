package com.csf.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Conexión JDBC a SQL Server (misma configuración que los proyectos anteriores, base CsfEvaluaDB). */
public class ConexionDB {

    private static final String URL = "jdbc:sqlserver://DESKTOP-O287UQH:1433;"
            + "databaseName=CsfEvaluaDB;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    private static final String USER = "sa";
    private static final String PASSWORD = "Mortadela1";

    private ConexionDB() {
    }

    /** Devuelve una conexión nueva en cada llamada; si falla, informa la causa real. */
    public static Connection getConexion() throws SQLException {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el controlador mssql-jdbc (revise la dependencia del pom.xml)", e);
        } catch (SQLException e) {
            throw new SQLException("No se pudo conectar a SQL Server (" + URL.split(";")[0] + ", base CsfEvaluaDB). Detalle técnico: "
                    + e.getMessage(), e.getSQLState(), e.getErrorCode(), e);
        }
    }

    /** Prueba la conexión: devuelve null si todo está bien o el mensaje del error. */
    public static String probar() {
        try (Connection c = getConexion()) {
            System.out.println("-> Conexión exitosa a SQL Server (CsfEvaluaDB)");
            return null;
        } catch (SQLException e) {
            return e.getMessage();
        }
    }
}
