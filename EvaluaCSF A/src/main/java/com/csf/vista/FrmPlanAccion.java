package com.csf.vista;

import com.csf.dao.ConsultaDAO;
import com.csf.modelo.Evaluacion;
import com.csf.modelo.ResultadoControl;
import com.csf.servicio.EvaluacionService;
import com.csf.servicio.ResultadoService;
import com.csf.servicio.Sesion;
import com.csf.util.Tabla;
import com.csf.util.ValidacionException;
import java.util.List;
import java.util.Locale;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 * Presupuesto y plan de acción por año para los controles con brecha.
 */
public class FrmPlanAccion extends javax.swing.JPanel implements Recargable {

    public FrmPlanAccion() {
        initComponents();
        Tema.panel(this);
        Tema.titulo(lblTitulo);
        Tema.tabla(tblBrechas);
        Tema.subtitulo(lblObjetivo);
        Tema.destacado(lblControl, 14f);
        Tema.primario(btnGuardar);
        chkSoloBrechas.setOpaque(false);
        presup = new JTextField[]{txtPresup1, txtPresup2, txtPresup3, txtPresup4, txtPresup5};
        plan = new JTextField[]{txtPlan1, txtPlan2, txtPlan3, txtPlan4, txtPlan5};
        etiquetasAnio = new JLabel[]{lblAnio1, lblAnio2, lblAnio3, lblAnio4, lblAnio5};
        etiquetasPlan = new JLabel[]{lblPlan1, lblPlan2, lblPlan3, lblPlan4, lblPlan5};
        tblBrechas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) alSeleccionar();
        });
        recargar();
    }

    private final ResultadoService servicio = new ResultadoService();
    private final ConsultaDAO consultas = new ConsultaDAO();
    private ResultadoControl actual;
    private boolean cargando = false;
    private JTextField[] presup;
    private JTextField[] plan;
    private JLabel[] etiquetasAnio;
    private JLabel[] etiquetasPlan;

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        chkSoloBrechas = new javax.swing.JCheckBox();
        lblObjetivo = new javax.swing.JLabel();
        scrBrechas = new javax.swing.JScrollPane();
        tblBrechas = new javax.swing.JTable();
        lblControl = new javax.swing.JLabel();
        lblAnio1 = new javax.swing.JLabel();
        txtPresup1 = new javax.swing.JTextField();
        lblPlan1 = new javax.swing.JLabel();
        txtPlan1 = new javax.swing.JTextField();
        lblAnio2 = new javax.swing.JLabel();
        txtPresup2 = new javax.swing.JTextField();
        lblPlan2 = new javax.swing.JLabel();
        txtPlan2 = new javax.swing.JTextField();
        lblAnio3 = new javax.swing.JLabel();
        txtPresup3 = new javax.swing.JTextField();
        lblPlan3 = new javax.swing.JLabel();
        txtPlan3 = new javax.swing.JTextField();
        lblAnio4 = new javax.swing.JLabel();
        txtPresup4 = new javax.swing.JTextField();
        lblPlan4 = new javax.swing.JLabel();
        txtPlan4 = new javax.swing.JTextField();
        lblAnio5 = new javax.swing.JLabel();
        txtPresup5 = new javax.swing.JTextField();
        lblPlan5 = new javax.swing.JLabel();
        txtPlan5 = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();

        lblTitulo.setText("Paso 5 · Plan de acción y presupuesto");
        chkSoloBrechas.setText("Mostrar solo los controles por debajo del nivel objetivo");
        chkSoloBrechas.setSelected(true);
        chkSoloBrechas.addActionListener(this::chkSoloBrechasActionPerformed);
        lblObjetivo.setText(" ");
        scrBrechas.setViewportView(tblBrechas);
        tblBrechas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N.º", "Código", "Control", "Puntaje", "Nivel", "Prioridad", "Responsable"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        lblControl.setText("Seleccione un control de la tabla");
        lblAnio1.setText("Presupuesto año 1:");
        lblPlan1.setText("Plan año 1:");
        lblAnio2.setText("Presupuesto año 2:");
        lblPlan2.setText("Plan año 2:");
        lblAnio3.setText("Presupuesto año 3:");
        lblPlan3.setText("Plan año 3:");
        lblAnio4.setText("Presupuesto año 4:");
        lblPlan4.setText("Plan año 4:");
        lblAnio5.setText("Presupuesto año 5:");
        lblPlan5.setText("Plan año 5:");
        btnGuardar.setText("Guardar presupuesto y plan");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chkSoloBrechas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrBrechas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblControl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblAnio1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAnio2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAnio3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAnio4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAnio5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtPresup1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPresup2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPresup3, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPresup4, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPresup5, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPlan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblPlan2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblPlan3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblPlan4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblPlan5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtPlan1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtPlan2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtPlan3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtPlan4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtPlan5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(chkSoloBrechas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lblObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(scrBrechas, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(lblControl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAnio1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPresup1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblPlan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPlan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAnio2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPresup2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblPlan2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPlan2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAnio3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPresup3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblPlan3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPlan3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAnio4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPresup4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblPlan4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPlan4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAnio5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPresup5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblPlan5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPlan5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void chkSoloBrechasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkSoloBrechasActionPerformed
        recargar();
    }//GEN-LAST:event_chkSoloBrechasActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try {
            if (actual == null) throw new ValidacionException("Seleccione un control de la tabla");
            for (int i = 0; i < 5; i++) {
                actual.getPresupuesto()[i] = dinero(presup[i].getText());
                actual.getPlan()[i] = plan[i].getText().trim();
            }
            servicio.guardarPlan(actual);
            Mensajes.info(this, "Presupuesto y plan guardados para " + actual.getCodigo() + ".");
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    @Override public void recargar() {
        try {
            int id = Sesion.evaluacionActiva();
            Evaluacion e = new EvaluacionService().obtener(id);
            for (int i = 0; i < 5; i++) {
                etiquetasAnio[i].setText("Presupuesto FY" + (e.getAnioInicio() + i) + ":");
                etiquetasPlan[i].setText("Plan FY" + (e.getAnioInicio() + i) + ":");
            }
            boolean evalua = !e.estaCerrada() && Sesion.getUsuario().getRol().puedeEvaluar();
            btnGuardar.setEnabled(evalua);
            for (JTextField t : presup) t.setEnabled(evalua);
            for (JTextField t : plan) t.setEnabled(evalua);
            Integer previo = Tablas.idSeleccionado(tblBrechas);
            cargando = true;
            Tabla t = consultas.brechas(id, chkSoloBrechas.isSelected());
            Tablas.llenar(tblBrechas, t);
            cargando = false;
            lblObjetivo.setText("Nivel objetivo de esta evaluación: " + e.getTierObjetivo() + "   ·   Controles listados: " + t.filas().size()
                    + (chkSoloBrechas.isSelected() ? " (con brecha, ordenados por prioridad)" : " (todos)"));
            if (previo == null || !Tablas.seleccionarId(tblBrechas, previo)) {
                if (tblBrechas.getRowCount() > 0) tblBrechas.setRowSelectionInterval(0, 0);
                else limpiarCampos();
            }
            alSeleccionar();
        } catch (Exception ex) {
            cargando = false;
            Tablas.llenar(tblBrechas, new Tabla(new String[]{"resultado_id", "codigo", "descripcion", "puntaje", "tier", "prioridad", "responsable"}, List.of()));
            limpiarCampos();
            Mensajes.error(this, ex);
        }
    }

    private void limpiarCampos() {
        actual = null;
        lblControl.setText("Seleccione un control de la tabla");
        for (int i = 0; i < 5; i++) {
            presup[i].setText("");
            plan[i].setText("");
        }
    }

    private void alSeleccionar() {
        if (cargando) return;
        Integer id = Tablas.idSeleccionado(tblBrechas);
        if (id == null) return;
        try {
            actual = servicio.dao().cargar(id);
            lblControl.setText(actual.getCodigo() + " — " + actual.getDescripcion());
            for (int i = 0; i < 5; i++) {
                double v = actual.getPresupuesto()[i];
                presup[i].setText(v == 0 ? "" : String.format(Locale.US, "%.2f", v));
                plan[i].setText(actual.getPlan()[i] == null ? "" : actual.getPlan()[i]);
            }
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }

    private static double dinero(String s) {
        String t = s == null ? "" : s.trim().replace(",", "").replace(" ", "");
        if (t.isEmpty()) return 0;
        try {
            return Double.parseDouble(t);
        } catch (NumberFormatException ex) {
            throw new ValidacionException("El presupuesto «" + s + "» no es un número válido");
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JCheckBox chkSoloBrechas;
    private javax.swing.JLabel lblObjetivo;
    private javax.swing.JScrollPane scrBrechas;
    private javax.swing.JTable tblBrechas;
    private javax.swing.JLabel lblControl;
    private javax.swing.JLabel lblAnio1;
    private javax.swing.JTextField txtPresup1;
    private javax.swing.JLabel lblPlan1;
    private javax.swing.JTextField txtPlan1;
    private javax.swing.JLabel lblAnio2;
    private javax.swing.JTextField txtPresup2;
    private javax.swing.JLabel lblPlan2;
    private javax.swing.JTextField txtPlan2;
    private javax.swing.JLabel lblAnio3;
    private javax.swing.JTextField txtPresup3;
    private javax.swing.JLabel lblPlan3;
    private javax.swing.JTextField txtPlan3;
    private javax.swing.JLabel lblAnio4;
    private javax.swing.JTextField txtPresup4;
    private javax.swing.JLabel lblPlan4;
    private javax.swing.JTextField txtPlan4;
    private javax.swing.JLabel lblAnio5;
    private javax.swing.JTextField txtPresup5;
    private javax.swing.JLabel lblPlan5;
    private javax.swing.JTextField txtPlan5;
    private javax.swing.JButton btnGuardar;
    // End of variables declaration//GEN-END:variables
}
