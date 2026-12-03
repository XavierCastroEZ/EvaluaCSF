package com.csf.util;

import java.util.List;

/** Resultado tabular genérico para mostrar consultas en las tablas de la interfaz. */
public record Tabla(String[] columnas, List<Object[]> filas) { }
