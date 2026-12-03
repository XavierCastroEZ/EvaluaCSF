package com.csf.vista;

import com.csf.dao.ConsultaDAO;
import com.csf.modelo.Tier;
import com.csf.servicio.EvaluacionService;
import com.csf.servicio.ReporteService;
import com.csf.servicio.Sesion;
import com.csf.util.Formato;
import com.csf.util.Tabla;
import java.awt.Color;
import java.io.File;
import java.nio.file.Path;
import java.util.List;
import javax.swing.JFileChooser;

/**
 * Resumen por función y categoría, gráfico de madurez e informe PDF (JasperReports).
 */
public class FrmResumen extends javax.swing.JPanel implements Recargable {

    public FrmResumen() {
        initComponents();
        Tema.panel(this);
        Tema.titulo(lblTitulo);
        Tema.destacado(lblGlobal, 16f);
        Tema.subtitulo(lblAvance);
        Tema.destacado(lblCategorias, 14f);
        Tema.tabla(tblFunciones);
        Tema.tabla(tblCategorias);
        Tema.primario(btnInforme);
        Tema.normal(btnActualizar);
        recargar();
    }

    private final ConsultaDAO consultas = new ConsultaDAO();
    private final ReporteService reportes = new ReporteService();

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblGlobal = new javax.swing.JLabel();
        lblAvance = new javax.swing.JLabel();
        scrFunciones = new javax.swing.JScrollPane();
        tblFunciones = new javax.swing.JTable();
        pnlBarras = new com.csf.vista.PnlBarras();
        lblCategorias = new javax.swing.JLabel();
        scrCategorias = new javax.swing.JScrollPane();
        tblCategorias = new javax.swing.JTable();
        btnInforme = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();

        lblTitulo.setText("Paso 4 · Resumen de la evaluación");
        lblGlobal.setText(" ");
        lblAvance.setText(" ");
        scrFunciones.setViewportView(tblFunciones);
        tblFunciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Función", "Nombre", "Puntaje", "Nivel", "Presupuesto"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        lblCategorias.setText("Detalle por categoría");
        scrCategorias.setViewportView(tblCategorias);
        tblCategorias.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Categoría", "Nombre", "Puntaje", "Nivel", "Evaluados", "Controles"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        btnInforme.setText("Exportar informe (PDF)");
        btnInforme.addActionListener(this::btnInformeActionPerformed);
        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblGlobal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAvance, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(scrFunciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(12, 12, 12)
                        .addComponent(pnlBarras, 200, 360, Short.MAX_VALUE))
                    .addComponent(lblCategorias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrCategorias, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnInforme, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addGap(8, 8, 8)
                        .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblGlobal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblAvance, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrFunciones, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(pnlBarras, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE))
                .addGap(8, 8, 8)
                .addComponent(lblCategorias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(scrCategorias, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnInforme, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnInformeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInformeActionPerformed
        try {
            int id = Sesion.evaluacionActiva();
            String base = new EvaluacionService().obtener(id).getNombre().replaceAll("[^A-Za-z0-9._-]+", "_");
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Guardar informe PDF");
            fc.setSelectedFile(new File("Informe-" + base + ".pdf"));
            fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Documento PDF (*.pdf)", "pdf"));
            if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
            Path destino = fc.getSelectedFile().toPath();
            if (!destino.toString().toLowerCase().endsWith(".pdf")) destino = Path.of(destino + ".pdf");
            reportes.exportarPdf(id, destino, pnlBarras.aImagen(900, 460));
            if (Mensajes.confirmar(this, "Informe PDF guardado.\n¿Desea abrirlo ahora?"))
                java.awt.Desktop.getDesktop().open(destino.toFile());
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnInformeActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        recargar();
    }//GEN-LAST:event_btnActualizarActionPerformed

    @Override public void recargar() {
        try {
            int id = Sesion.evaluacionActiva();
            Object[] g = consultas.global(id);
            double puntaje = ((Number) g[0]).doubleValue(), nivel = ((Number) g[1]).doubleValue(), avance = ((Number) g[2]).doubleValue();
            lblGlobal.setText(String.format("Madurez global: %s   ·   Nivel global: %.1f de 4 (%s)", Formato.porcentaje(puntaje), nivel, Tier.desdeNumero((int) Math.round(nivel)).getNombre()));
            lblGlobal.setForeground(puntaje > 0.8 ? new Color(0x2E7D32) : puntaje > 0.5 ? new Color(0x558B2F) : puntaje > 0.2 ? new Color(0xB26A00) : new Color(0xC62828));
            lblAvance.setText(String.format("Controles evaluados: %d de %d (%.1f %%)   ·   Nivel objetivo: %d", g[4], g[5], avance, (Integer) g[3]));
            Tabla funciones = consultas.resumenFunciones(id);
            Tablas.llenar(tblFunciones, funciones);
            Tablas.llenar(tblCategorias, consultas.resumenCategorias(id));
            String[] et = new String[funciones.filas().size()];
            double[] val = new double[et.length];
            int[] niv = new int[et.length];
            for (int i = 0; i < et.length; i++) {
                Object[] f = funciones.filas().get(i);
                et[i] = f[1] + " (" + f[0] + ")";
                val[i] = f[2] == null ? 0 : ((Number) f[2]).doubleValue();
                niv[i] = f[3] == null ? 1 : ((Number) f[3]).intValue();
            }
            pnlBarras.setDatosFunciones(et, val, niv, puntaje);
        } catch (Exception ex) {
            Tablas.llenar(tblFunciones, new Tabla(new String[]{"codigo", "nombre", "puntaje", "tier", "presupuesto"}, List.of()));
            Tablas.llenar(tblCategorias, new Tabla(new String[]{"codigo", "nombre", "puntaje", "tier", "evaluados", "controles"}, List.of()));
            pnlBarras.setDatosFunciones(new String[0], new double[0], new int[0], 0);
            Mensajes.error(this, ex);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblGlobal;
    private javax.swing.JLabel lblAvance;
    private javax.swing.JScrollPane scrFunciones;
    private javax.swing.JTable tblFunciones;
    private com.csf.vista.PnlBarras pnlBarras;
    private javax.swing.JLabel lblCategorias;
    private javax.swing.JScrollPane scrCategorias;
    private javax.swing.JTable tblCategorias;
    private javax.swing.JButton btnInforme;
    private javax.swing.JButton btnActualizar;
    // End of variables declaration//GEN-END:variables
}
