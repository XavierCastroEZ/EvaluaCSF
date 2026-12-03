package com.csf.vista;

import com.csf.util.NegocioException;
import com.csf.util.ValidacionException;
import java.awt.Component;
import javax.swing.JOptionPane;

/** Ventanas de aviso, confirmación y error en español. */
public final class Mensajes {
    private Mensajes() { }

    public static void error(Component padre, Exception ex) {
        String m = ex.getMessage() == null ? ex.toString() : ex.getMessage();
        if (!(ex instanceof NegocioException) && !(ex instanceof ValidacionException)) {
            ex.printStackTrace();
            m = "Ocurrió un error inesperado: " + m;
        }
        JOptionPane.showMessageDialog(padre, m, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    public static void info(Component padre, String mensaje) {
        JOptionPane.showMessageDialog(padre, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public static boolean confirmar(Component padre, String mensaje) {
        return JOptionPane.showConfirmDialog(padre, mensaje, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public static String pedir(Component padre, String mensaje, String inicial) {
        return (String) JOptionPane.showInputDialog(padre, mensaje, "Escriba un valor", JOptionPane.PLAIN_MESSAGE, null, null, inicial);
    }
}
