package com.csf.vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;

/** Colores y fuentes comunes de la aplicación. */
public final class Tema {
    private Tema() { }

    public static final Color OSCURO = new Color(0x2B3038);
    public static final Color SELECCION = new Color(0x474D57);
    public static final Color HOVER = new Color(0x3B424D);
    public static final Color CLARO = new Color(0xE5E7EB);
    public static final Color FONDO = new Color(0xF3F4F6);
    public static final Color ACENTO = new Color(0x2F80ED);
    public static final Color PELIGRO = new Color(0xD64545);
    public static final Color TEXTO_SUAVE = new Color(0x4B5563);

    public static void titulo(JLabel l) {
        l.setFont(l.getFont().deriveFont(Font.BOLD, 22f));
        l.setForeground(OSCURO);
    }

    public static void subtitulo(JLabel l) {
        l.setFont(l.getFont().deriveFont(Font.PLAIN, 14f));
        l.setForeground(TEXTO_SUAVE);
    }

    public static void destacado(JLabel l, float tam) {
        l.setFont(l.getFont().deriveFont(Font.BOLD, tam));
    }

    public static void primario(JButton b) {
        b.setBackground(ACENTO);
        b.setForeground(Color.WHITE);
        b.putClientProperty("JButton.buttonType", "roundRect");
    }

    public static void peligro(JButton b) {
        b.setForeground(PELIGRO);
        b.putClientProperty("JButton.buttonType", "roundRect");
    }

    public static void normal(JButton b) {
        b.putClientProperty("JButton.buttonType", "roundRect");
    }

    public static void panel(JComponent p) {
        p.setBackground(Color.WHITE);
        p.setOpaque(true);
    }

    public static void tabla(JTable t) {
        t.setRowHeight(26);
        t.setShowVerticalLines(false);
        t.setGridColor(new Color(0xE5E7EB));
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setFillsViewportHeight(true);
        t.setSelectionBackground(new Color(0xDDE3EA));
        t.setSelectionForeground(new Color(0x111827));
    }
}
