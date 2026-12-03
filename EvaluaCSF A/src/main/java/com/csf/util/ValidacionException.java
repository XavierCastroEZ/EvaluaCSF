package com.csf.util;

/** Dato de entrada inválido (se detecta antes de llegar a la base de datos). */
public class ValidacionException extends RuntimeException {
    public ValidacionException(String mensaje) { super(mensaje); }
}
