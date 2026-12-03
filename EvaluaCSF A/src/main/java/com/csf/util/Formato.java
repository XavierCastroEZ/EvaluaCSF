package com.csf.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/** Formato de valores y encabezados para el usuario (todo en español). */
public final class Formato {
    private Formato() { }

    private static final Map<String, String> ENCABEZADOS = Map.ofEntries(
        Map.entry("id", "N.º"), Map.entry("codigo", "Código"), Map.entry("nombre", "Nombre"), Map.entry("descripcion", "Descripción"),
        Map.entry("control", "Control"), Map.entry("funcion", "Función"), Map.entry("categoria", "Categoría"),
        Map.entry("puntaje", "Puntaje"), Map.entry("nivel", "Nivel"), Map.entry("tier", "Nivel"), Map.entry("prioridad", "Prioridad"),
        Map.entry("evaluado", "Evaluado"), Map.entry("responsable", "Responsable"), Map.entry("organizacion", "Organización"),
        Map.entry("fecha", "Fecha"), Map.entry("anio_inicio", "Año inicial"), Map.entry("objetivo", "Nivel objetivo"),
        Map.entry("estado", "Estado"), Map.entry("avance", "Avance (%)"), Map.entry("presupuesto", "Presupuesto"),
        Map.entry("total", "Total"), Map.entry("usuario", "Usuario"), Map.entry("rol", "Rol"), Map.entry("activo", "Activo"),
        Map.entry("tabla", "Tabla"), Map.entry("operacion", "Operación"), Map.entry("detalle", "Detalle"),
        Map.entry("puntaje_a", "Puntaje A"), Map.entry("puntaje_b", "Puntaje B"), Map.entry("tier_a", "Nivel A"),
        Map.entry("tier_b", "Nivel B"), Map.entry("diferencia", "Diferencia"), Map.entry("dimension", "Dimensión"),
        Map.entry("valor", "Valor"), Map.entry("rango", "Rango"), Map.entry("probabilidad", "Probabilidad"),
        Map.entry("impacto", "Impacto"), Map.entry("riesgo", "Riesgo"), Map.entry("definicion", "Definición"),
        Map.entry("amarillo", "Amarillo"), Map.entry("verde", "Verde"), Map.entry("numero", "Número"),
        Map.entry("controles", "Controles"), Map.entry("evaluados", "Evaluados"), Map.entry("orden", "Orden"), Map.entry("puntos", "Puntos"));

    public static String encabezado(String col) {
        String e = ENCABEZADOS.get(col.toLowerCase());
        if (e != null) return e;
        String t = col.replace('_', ' ');
        return t.isEmpty() ? t : Character.toUpperCase(t.charAt(0)) + t.substring(1);
    }

    public static String valor(Object v) {
        if (v == null) return "";
        if (v instanceof Boolean b) return b ? "Sí" : "No";
        if (v instanceof java.sql.Timestamp t) return t.toLocalDateTime().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        if (v instanceof java.sql.Date d) return d.toLocalDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        if (v instanceof BigDecimal || v instanceof Double) return new DecimalFormat("#,##0.00").format(((Number) v).doubleValue());
        return String.valueOf(v);
    }

    /** Puntaje (0 a 1) mostrado como porcentaje: 0.556 → «55.6 %». */
    public static String puntaje(double p) { return porcentaje(p); }

    public static String porcentaje(double fraccion) { return String.format(java.util.Locale.US, "%.1f %%", fraccion * 100); }

    /** Diferencia con signo, por ejemplo «+12.5 %». */
    public static String porcentajeConSigno(double fraccion) { return String.format(java.util.Locale.US, "%+.1f %%", fraccion * 100); }

    public static String dinero(double d) { return new DecimalFormat("#,##0.00").format(d); }
}
