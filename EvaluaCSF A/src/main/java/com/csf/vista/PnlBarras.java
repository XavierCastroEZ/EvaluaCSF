package com.csf.vista;

import com.csf.util.Formato;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

/**
 * Gráfico de barras horizontales. Dos modos:
 * <ul>
 * <li><b>Madurez por función</b> (setDatosFunciones): barras azules para nivel 3 o más y naranja para nivel 2 o menos,
 * líneas punteadas en 20 %, 50 % y 80 %, línea negra con la madurez global y el texto «67.3 % · Nivel 3» junto a cada barra.</li>
 * <li><b>Comparación</b> (setDatos con dos series): dos barras por función, en porcentaje.</li>
 * </ul>
 */
public class PnlBarras extends JPanel {
    private static final Color AZUL = new Color(0x2E86C1);
    private static final Color NARANJA = new Color(0xE67E22);
    private static final Color GRIS = new Color(0x888888);

    private String[] etiquetas = new String[0];
    private double[] serieA = new double[0];
    private double[] serieB = null;
    private int[] niveles = null;
    private double global = 0;
    private String nombreA = "", nombreB = "";

    public PnlBarras() {
        setOpaque(false);
        setPreferredSize(new Dimension(520, 280));
    }

    /** Madurez promedio por función (0 a 1), su nivel (1 a 4) y la madurez global. */
    public void setDatosFunciones(String[] etiquetas, double[] valores, int[] niveles, double global) {
        this.etiquetas = etiquetas;
        this.serieA = valores;
        this.serieB = null;
        this.niveles = niveles;
        this.global = global;
        repaint();
    }

    /** Comparación de dos evaluaciones (valores de 0 a 1). */
    public void setDatos(String[] etiquetas, double[] serieA, double[] serieB, String nombreA, String nombreB) {
        this.etiquetas = etiquetas;
        this.serieA = serieA;
        this.serieB = serieB;
        this.niveles = null;
        this.nombreA = nombreA;
        this.nombreB = nombreB;
        repaint();
    }

    /** Dibuja el gráfico sobre fondo blanco (para el informe PDF). */
    public BufferedImage aImagen(int ancho, int alto) {
        BufferedImage img = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, ancho, alto);
        dibujar(g, ancho, alto, ancho / 70f + 6f);
        g.dispose();
        return img;
    }

    @Override protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        dibujar(g2, getWidth(), getHeight(), 12f);
        g2.dispose();
    }

    private void dibujar(Graphics2D g2, int w, int h, float tamFuente) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setFont(new Font(Font.SERIF, Font.PLAIN, Math.round(tamFuente)));
        FontMetrics fm = g2.getFontMetrics();
        int n = etiquetas.length;
        if (n == 0 || w < 200 || h < 120) {
            g2.setColor(Tema.TEXTO_SUAVE);
            g2.drawString("Sin datos para mostrar", 12, 24);
            return;
        }
        boolean comparar = serieB != null;
        int ancho = 0;
        for (String e : etiquetas) ancho = Math.max(ancho, fm.stringWidth(e));
        int izq = ancho + 18, der = fm.stringWidth("00.0 %  ·  Nivel 0") + 24;
        if (comparar) der = fm.stringWidth("100.0 %") + 16;
        int arriba = comparar ? fm.getHeight() + 14 : fm.getHeight() + 8;
        int abajo = fm.getHeight() * 2 + 14;
        int areaW = w - izq - der, areaH = h - arriba - abajo;
        if (areaW <= 0 || areaH <= 0) return;

        // líneas de referencia punteadas en 20 %, 50 % y 80 %
        for (double ref : new double[]{0.2, 0.5, 0.8}) {
            int x = izq + (int) Math.round(areaW * ref);
            g2.setColor(GRIS);
            g2.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[]{4f, 4f}, 0f));
            g2.drawLine(x, arriba, x, arriba + areaH);
            g2.setStroke(new BasicStroke(1f));
            String t = Math.round(ref * 100) + " %";
            g2.drawString(t, x - fm.stringWidth(t) / 2, arriba - 6);
        }
        // barras
        int fila = areaH / n;
        int grosor = comparar ? Math.max(6, (fila - 8) / 2) : Math.max(10, (int) (fila * 0.62));
        int xGlobal = izq + (int) Math.round(areaW * Math.max(0, Math.min(1, global)));
        for (int i = 0; i < n; i++) {
            int bloque = comparar ? grosor * 2 + 2 : grosor;
            int y = arriba + i * fila + (fila - bloque) / 2;
            g2.setColor(Color.BLACK);
            g2.drawString(etiquetas[i], izq - 10 - fm.stringWidth(etiquetas[i]), y + bloque / 2 + fm.getAscent() / 2 - 2);
            int fin = izq + (int) Math.round(areaW * Math.max(0, Math.min(1, serieA[i])));
            if (!comparar) {
                int nivel = niveles != null && i < niveles.length ? niveles[i] : 1;
                g2.setColor(nivel >= 3 ? AZUL : NARANJA);
                g2.fillRect(izq, y, Math.max(fin - izq, 2), grosor);
                g2.setColor(Color.BLACK);
                String t = Formato.porcentaje(serieA[i]) + "  ·  Nivel " + nivel;
                int xt = Math.max(fin, xGlobal) + 10;
                g2.drawString(t, xt, y + grosor / 2 + fm.getAscent() / 2 - 2);
            } else {
                g2.setColor(GRIS);
                g2.fillRect(izq, y, Math.max(fin - izq, 2), grosor);
                g2.setColor(Color.BLACK);
                g2.drawString(Formato.porcentaje(serieA[i]), fin + 6, y + grosor / 2 + fm.getAscent() / 2 - 2);
                int fin2 = izq + (int) Math.round(areaW * Math.max(0, Math.min(1, serieB[i])));
                g2.setColor(Tema.ACENTO);
                g2.fillRect(izq, y + grosor + 2, Math.max(fin2 - izq, 2), grosor);
                g2.setColor(Color.BLACK);
                g2.drawString(Formato.porcentaje(serieB[i]), fin2 + 6, y + grosor + 2 + grosor / 2 + fm.getAscent() / 2 - 2);
            }
        }
        // línea de madurez global (negra, continua)
        if (!comparar) {
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(1.6f));
            g2.drawLine(xGlobal, arriba, xGlobal, arriba + areaH);
            g2.setStroke(new BasicStroke(1f));
            g2.setFont(g2.getFont().deriveFont(tamFuente - 1f));
            g2.drawString("Global " + Formato.porcentaje(global), xGlobal + 5, arriba + areaH - 4);
            g2.setFont(g2.getFont().deriveFont(tamFuente));
        }
        // ejes: izquierdo e inferior, con marcas cada 20
        g2.setColor(Color.BLACK);
        g2.drawLine(izq, arriba, izq, arriba + areaH);
        g2.drawLine(izq, arriba + areaH, izq + areaW, arriba + areaH);
        for (int v = 0; v <= 100; v += 20) {
            int x = izq + areaW * v / 100;
            g2.drawLine(x, arriba + areaH, x, arriba + areaH + 4);
            String t = String.valueOf(v);
            g2.drawString(t, x - fm.stringWidth(t) / 2, arriba + areaH + 6 + fm.getAscent());
        }
        String eje = "Madurez promedio (% del máximo posible)";
        g2.drawString(eje, izq + (areaW - fm.stringWidth(eje)) / 2, h - 6);
        if (comparar) {
            g2.setColor(GRIS); g2.fillRect(izq, 4, 10, 10);
            g2.setColor(Color.BLACK); g2.drawString(nombreA, izq + 14, 14);
            int x2 = izq + 24 + fm.stringWidth(nombreA) + 16;
            g2.setColor(Tema.ACENTO); g2.fillRect(x2, 4, 10, 10);
            g2.setColor(Color.BLACK); g2.drawString(nombreB, x2 + 14, 14);
        }
    }
}
