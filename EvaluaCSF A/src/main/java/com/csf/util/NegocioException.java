package com.csf.util;

/** Error de regla de negocio o de base de datos con un mensaje entendible para el usuario. */
public class NegocioException extends Exception {
    public NegocioException(String mensaje) { super(mensaje); }
}
