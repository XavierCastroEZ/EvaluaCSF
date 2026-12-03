package com.csf.vista;

import com.csf.dao.ConsultaDAO;
import com.csf.modelo.Evaluacion;
import com.csf.modelo.Tier;
import com.csf.servicio.EvaluacionService;
import com.csf.servicio.Sesion;
import com.csf.util.Formato;

/**
 * Pantalla de inicio: información general y metodología del NIST CSF 2.0, y estado de la evaluación activa.
 */
public class FrmInicio extends javax.swing.JPanel implements Recargable {

    public FrmInicio() {
        initComponents();
        Tema.panel(this);
        Tema.titulo(lblTitulo);
        Tema.subtitulo(lblIntro);
        Tema.destacado(lblEstadoTitulo, 16f);
        Tema.destacado(lblEvaluacion, 15f);
        pbAvance.setStringPainted(true);
        edpMetodologia.setText("<html><body style='font-family:SansSerif;font-size:12pt;margin:8px'>"
            + "<h2>¿Qué es el NIST CSF 2.0?</h2>"
            + "<p>El <b>Marco de Ciberseguridad (CSF) 2.0</b> del Instituto Nacional de Estándares y Tecnología de EE. UU. (NIST) es una guía voluntaria para "
            + "entender, evaluar y mejorar la gestión de los riesgos de ciberseguridad de cualquier organización, sin importar su tamaño o sector.</p>"
            + "<h3>Estructura del marco</h3>"
            + "<ul><li><b>6 funciones:</b> Gobernar (GV), Identificar (ID), Proteger (PR), Detectar (DE), Responder (RS) y Recuperar (RC).</li>"
            + "<li><b>22 categorías</b> que agrupan los resultados esperados de cada función.</li>"
            + "<li><b>106 subcategorías (controles)</b> que se evalúan una por una en este sistema.</li></ul>"
            + "<h3>Metodología de evaluación</h3>"
            + "<ul><li>Cada control se mide en cuatro dimensiones: <b>Proceso</b> (hasta 50 puntos), <b>Política</b> (20), <b>Documentación</b> (20) y <b>Automatización</b> (10).</li>"
            + "<li>El puntaje del control es la suma de esos puntos y se expresa como <b>porcentaje</b> del máximo posible (0 % a 100 %).</li>"
            + "<li>El puntaje de una categoría es el promedio de sus controles, y el de una función, el promedio de sus categorías.</li>"
            + "<li>La <b>madurez global</b> resume el promedio de las seis funciones. Los controles aún sin evaluar cuentan como 0.</li></ul>"
            + "<h3>Niveles de implementación (tiers)</h3>"
            + "<table cellpadding='3'><tr><td><b>Nivel 1 · Parcial</b></td><td>hasta 20 %</td></tr>"
            + "<tr><td><b>Nivel 2 · Informado sobre riesgos</b></td><td>más de 20 % y hasta 50 %</td></tr>"
            + "<tr><td><b>Nivel 3 · Repetible</b></td><td>más de 50 % y hasta 80 %</td></tr>"
            + "<tr><td><b>Nivel 4 · Adaptativo</b></td><td>más de 80 %</td></tr></table>"
            + "<p>Los resultados permiten ubicar brechas frente al nivel objetivo, priorizar acciones, presupuestar por año y comparar el avance entre evaluaciones.</p>"
            + "<p style='color:#6b7280'>Fuente: NIST Cybersecurity Framework (CSF) 2.0, 2024. Textos traducidos al español.</p></body></html>");
        edpMetodologia.setCaretPosition(0);
        recargar();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblIntro = new javax.swing.JLabel();
        scrMetodologia = new javax.swing.JScrollPane();
        edpMetodologia = new javax.swing.JEditorPane();
        lblEstadoTitulo = new javax.swing.JLabel();
        lblEvaluacion = new javax.swing.JLabel();
        pbAvance = new javax.swing.JProgressBar();
        lblAvance = new javax.swing.JLabel();
        lblNivelGlobal = new javax.swing.JLabel();

        lblTitulo.setText("Bienvenido a EvaluaCSF");
        lblIntro.setText("Evalúe la madurez de ciberseguridad de su organización con el marco NIST CSF 2.0.");
        scrMetodologia.setViewportView(edpMetodologia);
        edpMetodologia.setEditable(false);
        edpMetodologia.setContentType("text/html");
        lblEstadoTitulo.setText("Evaluación activa");
        lblEvaluacion.setText(" ");
        lblAvance.setText(" ");
        lblNivelGlobal.setText(" ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblIntro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrMetodologia, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblEstadoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblEvaluacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pbAvance, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblAvance, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNivelGlobal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblIntro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(scrMetodologia, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addGap(14, 14, 14)
                .addComponent(lblEstadoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblEvaluacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pbAvance, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblAvance, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblNivelGlobal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    @Override public void recargar() {
        try {
            if (Sesion.getEvaluacionId() == null) {
                lblEvaluacion.setText("Aún no hay una evaluación activa. Cree una en «Evaluaciones».");
                pbAvance.setValue(0);
                lblAvance.setText(" ");
                lblNivelGlobal.setText(" ");
                return;
            }
            int id = Sesion.evaluacionActiva();
            Evaluacion e = new EvaluacionService().obtener(id);
            Object[] g = new ConsultaDAO().global(id);
            double avance = ((Number) g[2]).doubleValue();
            lblEvaluacion.setText(e.getNombre() + "   ·   " + e.getEstado());
            pbAvance.setValue((int) Math.round(avance));
            lblAvance.setText(String.format("Controles evaluados: %d de %d (%.1f %%)", g[4], g[5], avance));
            lblNivelGlobal.setText(String.format("Madurez global: %s  ·  Nivel global: %.1f de 4 (%s)  ·  Nivel objetivo: %d",
                    Formato.porcentaje(((Number) g[0]).doubleValue()), ((Number) g[1]).doubleValue(),
                    Tier.desdeNumero((int) Math.round(((Number) g[1]).doubleValue())).getNombre(), (Integer) g[3]));
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblIntro;
    private javax.swing.JScrollPane scrMetodologia;
    private javax.swing.JEditorPane edpMetodologia;
    private javax.swing.JLabel lblEstadoTitulo;
    private javax.swing.JLabel lblEvaluacion;
    private javax.swing.JProgressBar pbAvance;
    private javax.swing.JLabel lblAvance;
    private javax.swing.JLabel lblNivelGlobal;
    // End of variables declaration//GEN-END:variables
}
