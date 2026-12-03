package com.csf.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/** Contraseñas: se guardan con sal aleatoria y SHA-256, nunca en texto plano. */
public final class Seguridad {
    private Seguridad() { }

    public static String generarSal() {
        byte[] b = new byte[16];
        new SecureRandom().nextBytes(b);
        return hex(b);
    }

    public static String hash(String sal, String clave) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return hex(md.digest((sal + clave).getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /** La clave debe tener 8 o más caracteres, con mayúscula, minúscula y número. */
    public static void validarClave(String clave) {
        if (clave == null || clave.length() < 8 || !clave.matches(".*[A-Z].*") || !clave.matches(".*[a-z].*") || !clave.matches(".*\\d.*"))
            throw new ValidacionException("La contraseña debe tener al menos 8 caracteres, con mayúscula, minúscula y número");
    }

    private static String hex(byte[] b) {
        StringBuilder sb = new StringBuilder();
        for (byte x : b) sb.append(String.format("%02x", x));
        return sb.toString();
    }
}
