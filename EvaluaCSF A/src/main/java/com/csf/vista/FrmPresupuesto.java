package com.csf.vista;

import com.csf.dao.ConsultaDAO;
import com.csf.servicio.Sesion;
import com.csf.util.Formato;
import com.csf.util.Tabla;
import java.util.List;

/**
 * Presupuesto por categoría y año (se captura en el paso 5).
 */
public class FrmPresupuesto extends javax.swing.JPanel implements Recargable {

    public FrmPresupuesto() {
        initComponents();
        Tema.panel(this);
        Tema.titulo(lblTitulo);
        Tema.destacado(lblTotal, 16f);
        Tema.tabla(tblPresupuesto);
        Tema.normal(btnActualizar);
        recargar();
    }

    private final ConsultaDAO consultas = new ConsultaDAO();

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        scrPresupuesto = new javax.swing.JScrollPane();
        tblPresupuesto = new javax.swing.JTable();
        btnActualizar = new javax.swing.JButton();

        lblTitulo.setText("Paso 6 · Presupuesto del plan");
        lblTotal.setText(" ");
        scrPresupuesto.setViewportView(tblPresupuesto);
        tblPresupuesto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Función", "Categoría", "Año 1", "Año 2", "Año 3", "Año 4", "Año 5", "Total"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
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
                    .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrPresupuesto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(scrPresupuesto, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        recargar();
    }//GEN-LAST:event_btnActualizarActionPerformed

    @Override public void recargar() {
        try {
            int id = Sesion.evaluacionActiva();
            int base = consultas.anioInicio(id);
            Tabla t = consultas.presupuesto(id);
            String[] enc = {"Función", "Categoría", "FY" + base, "FY" + (base + 1), "FY" + (base + 2), "FY" + (base + 3), "FY" + (base + 4), "Total"};
            Tablas.llenar(tblPresupuesto, t, enc);
            double total = 0;
            for (Object[] f : t.filas()) total += ((Number) f[7]).doubleValue();
            lblTotal.setText("Presupuesto total del plan: " + Formato.dinero(total) + "   (cinco años, desde FY" + base + ")");
        } catch (Exception ex) {
            Tablas.llenar(tblPresupuesto, new Tabla(new String[]{"funcion", "categoria", "a1", "a2", "a3", "a4", "a5", "total"}, List.of()));
            Mensajes.error(this, ex);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JScrollPane scrPresupuesto;
    private javax.swing.JTable tblPresupuesto;
    private javax.swing.JButton btnActualizar;
    // End of variables declaration//GEN-END:variables
}
