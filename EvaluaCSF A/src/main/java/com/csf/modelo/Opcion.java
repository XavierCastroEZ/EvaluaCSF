package com.csf.modelo;

/** Elemento de una lista desplegable: el usuario ve el texto y el sistema guarda el id. */
public record Opcion(int id, String texto) {
    @Override public String toString() { return texto; }
}
