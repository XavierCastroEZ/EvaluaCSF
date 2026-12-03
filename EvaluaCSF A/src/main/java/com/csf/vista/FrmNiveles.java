package com.csf.vista;

import com.csf.dao.CatalogoDAO;

/**
 * Niveles de madurez: descripción de cada nivel de proceso, política, documentación y automatización, y cómo se calcula el puntaje.
 */
public class FrmNiveles extends javax.swing.JPanel implements Recargable {

    public FrmNiveles() {
        initComponents();
        Tema.panel(this);
        Tema.titulo(lblTitulo);
        Tema.tabla(tblNiveles);
        txtExplicacion.setBackground(new java.awt.Color(0xF9FAFB));
        recargar();
    }

    private final CatalogoDAO catalogo = new CatalogoDAO();

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblTema = new javax.swing.JLabel();
        cmbTema = new javax.swing.JComboBox<>();
        scrExplicacion = new javax.swing.JScrollPane();
        txtExplicacion = new javax.swing.JTextArea();
        scrNiveles = new javax.swing.JScrollPane();
        tblNiveles = new javax.swing.JTable();

        lblTitulo.setText("Paso 8 · Niveles de madurez");
        lblTema.setText("Tema:");
        cmbTema.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cómo se calcula el puntaje (niveles de madurez)", "Niveles del marco (tiers)"}));
        cmbTema.addActionListener(this::cmbTemaActionPerformed);
        scrExplicacion.setViewportView(txtExplicacion);
        txtExplicacion.setColumns(20);
        txtExplicacion.setRows(6);
        txtExplicacion.setEditable(false);
        txtExplicacion.setLineWrap(true);
        txtExplicacion.setWrapStyleWord(true);
        scrNiveles.setViewportView(tblNiveles);
        tblNiveles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Dimensión", "Nivel", "Descripción", "Puntos"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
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
                            .addComponent(lblTema, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbTema, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(scrExplicacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scrNiveles, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                        .addComponent(lblTema, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbTema, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10)
                .addComponent(scrExplicacion, 120, 130, 130)
                .addGap(10, 10, 10)
                .addComponent(scrNiveles, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbTemaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTemaActionPerformed
        recargar();
    }//GEN-LAST:event_cmbTemaActionPerformed

    @Override public void recargar() {
        try {
            if (cmbTema.getSelectedIndex() == 0) {
                txtExplicacion.setText("CÓMO SE CALCULA EL PUNTAJE\n"
                    + "• Cada control se evalúa en cuatro dimensiones. Los puntos máximos son: Proceso 50, Política 20, Documentación 20 y Automatización 10 (suman 100).\n"
                    + "• Puntaje del control = suma de los puntos de los cuatro niveles elegidos, mostrado como porcentaje (0 % a 100 %).\n"
                    + "• Puntaje de la categoría = promedio de sus controles. Puntaje de la función = promedio de sus categorías.\n"
                    + "• Nivel: más de 80 % = 4 Adaptativo · más de 50 % = 3 Repetible · más de 20 % = 2 Informado sobre riesgos · en otro caso = 1 Parcial.\n"
                    + "• Nivel global = promedio de los niveles de las seis funciones. Los controles sin evaluar cuentan como 0.\n"
                    + "• La tabla describe cada nivel; al evaluar un control, elija el nivel que mejor describa la situación real.");
                Tablas.llenar(tblNiveles, catalogo.nivelesMadurez(), new String[]{"Dimensión", "Nivel", "Descripción", "Puntos"});
            } else {
                txtExplicacion.setText("NIVELES DEL MARCO (TIERS)\n"
                    + "Describen qué tan maduras son las prácticas de gestión de riesgos de ciberseguridad de la organización. "
                    + "Las columnas «Amarillo» y «Verde» son los rangos de referencia de cumplimiento de la plantilla.");
                Tablas.llenar(tblNiveles, catalogo.tiers());
            }
            txtExplicacion.setCaretPosition(0);
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTema;
    private javax.swing.JComboBox<String> cmbTema;
    private javax.swing.JScrollPane scrExplicacion;
    private javax.swing.JTextArea txtExplicacion;
    private javax.swing.JScrollPane scrNiveles;
    private javax.swing.JTable tblNiveles;
    // End of variables declaration//GEN-END:variables
}
