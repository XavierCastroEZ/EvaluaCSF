package com.csf.vista;

import com.csf.dao.ConsultaDAO;
import com.csf.modelo.Opcion;
import com.csf.servicio.Sesion;
import com.csf.util.Tabla;
import com.csf.util.ValidacionException;
import java.util.List;
import javax.swing.DefaultComboBoxModel;

/**
 * Comparación de dos evaluaciones por función (progreso entre períodos).
 */
public class FrmComparar extends javax.swing.JPanel implements Recargable {

    public FrmComparar() {
        initComponents();
        Tema.panel(this);
        Tema.titulo(lblTitulo);
        Tema.tabla(tblComparacion);
        Tema.primario(btnComparar);
        Tema.destacado(lblConclusion, 14f);
        recargar();
    }

    private final ConsultaDAO consultas = new ConsultaDAO();

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblA = new javax.swing.JLabel();
        cmbEvaluacionA = new javax.swing.JComboBox<>();
        lblB = new javax.swing.JLabel();
        cmbEvaluacionB = new javax.swing.JComboBox<>();
        btnComparar = new javax.swing.JButton();
        lblConclusion = new javax.swing.JLabel();
        scrComparacion = new javax.swing.JScrollPane();
        tblComparacion = new javax.swing.JTable();
        pnlBarras = new com.csf.vista.PnlBarras();

        lblTitulo.setText("Paso 7 · Comparar evaluaciones");
        lblA.setText("Evaluación anterior (A):");
        lblB.setText("Evaluación nueva (B):");
        btnComparar.setText("Comparar");
        btnComparar.addActionListener(this::btnCompararActionPerformed);
        lblConclusion.setText(" ");
        scrComparacion.setViewportView(tblComparacion);
        tblComparacion.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Función", "Nombre", "Puntaje A", "Nivel A", "Puntaje B", "Nivel B", "Diferencia"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbEvaluacionA, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbEvaluacionB, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnComparar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(lblConclusion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(scrComparacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(12, 12, 12)
                        .addComponent(pnlBarras, 200, 380, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbEvaluacionA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbEvaluacionB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnComparar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(lblConclusion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrComparacion, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                    .addComponent(pnlBarras, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE))
                .addGap(16, 16, 16))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCompararActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCompararActionPerformed
        try {
            Opcion a = (Opcion) cmbEvaluacionA.getSelectedItem();
            Opcion b = (Opcion) cmbEvaluacionB.getSelectedItem();
            if (a == null || b == null) throw new ValidacionException("Elija las dos evaluaciones que desea comparar");
            if (a.id() == b.id()) throw new ValidacionException("Elija dos evaluaciones distintas");
            Tabla t = consultas.comparar(a.id(), b.id());
            Tablas.llenar(tblComparacion, t);
            String[] et = new String[t.filas().size()];
            double[] va = new double[et.length], vb = new double[et.length];
            int mejoran = 0;
            double suma = 0;
            for (int i = 0; i < et.length; i++) {
                Object[] f = t.filas().get(i);
                et[i] = String.valueOf(f[0]);
                va[i] = ((Number) f[2]).doubleValue();
                vb[i] = ((Number) f[4]).doubleValue();
                double dif = ((Number) f[6]).doubleValue();
                if (dif > 0.0001) mejoran++;
                suma += dif;
            }
            pnlBarras.setDatos(et, va, vb, "A", "B");
            lblConclusion.setText(String.format("La evaluación B mejoró en %d de %d funciones. Cambio promedio de la madurez: %s", mejoran, et.length, com.csf.util.Formato.porcentajeConSigno(suma / Math.max(1, et.length))));
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnCompararActionPerformed

    @Override public void recargar() {
        try {
            List<Opcion> lista = consultas.opcionesEvaluaciones();
            DefaultComboBoxModel<Opcion> ma = new DefaultComboBoxModel<>(lista.toArray(new Opcion[0]));
            DefaultComboBoxModel<Opcion> mb = new DefaultComboBoxModel<>(lista.toArray(new Opcion[0]));
            cmbEvaluacionA.setModel(ma);
            cmbEvaluacionB.setModel(mb);
            // B = evaluación activa; A = la que le sigue en antigüedad
            int ib = 0;
            for (int i = 0; i < lista.size(); i++) if (Sesion.getEvaluacionId() != null && lista.get(i).id() == Sesion.getEvaluacionId()) ib = i;
            if (!lista.isEmpty()) {
                cmbEvaluacionB.setSelectedIndex(ib);
                cmbEvaluacionA.setSelectedIndex(Math.min(lista.size() - 1, ib + 1));
            }
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblA;
    private javax.swing.JComboBox<com.csf.modelo.Opcion> cmbEvaluacionA;
    private javax.swing.JLabel lblB;
    private javax.swing.JComboBox<com.csf.modelo.Opcion> cmbEvaluacionB;
    private javax.swing.JButton btnComparar;
    private javax.swing.JLabel lblConclusion;
    private javax.swing.JScrollPane scrComparacion;
    private javax.swing.JTable tblComparacion;
    private com.csf.vista.PnlBarras pnlBarras;
    // End of variables declaration//GEN-END:variables
}
