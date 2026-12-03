package com.csf.vista;

import com.csf.modelo.Evaluacion;
import com.csf.servicio.EvaluacionService;
import com.csf.servicio.Sesion;
import com.csf.util.ValidacionException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Alta, copia, cierre y eliminación de evaluaciones.
 */
public class FrmEvaluaciones extends javax.swing.JPanel implements Recargable {

    public FrmEvaluaciones() {
        initComponents();
        Tema.panel(this);
        Tema.titulo(lblTitulo);
        Tema.tabla(tblEvaluaciones);
        Tema.primario(btnCrear);
        for (javax.swing.JButton b : new javax.swing.JButton[]{btnGuardar, btnClonar, btnLimpiar, btnActivar, btnCerrar, btnReabrir}) Tema.normal(b);
        Tema.peligro(btnEliminar);
        txtFecha.setText(LocalDate.now().toString());
        txtAnio.setText(String.valueOf(LocalDate.now().getYear()));
        cmbObjetivo.setSelectedIndex(2);
        tblEvaluaciones.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) llenarDesdeSeleccion();
        });
        recargar();
    }

    private final EvaluacionService servicio = new EvaluacionService();

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblOrganizacion = new javax.swing.JLabel();
        txtOrganizacion = new javax.swing.JTextField();
        lblResponsable = new javax.swing.JLabel();
        txtResponsable = new javax.swing.JTextField();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblAnio = new javax.swing.JLabel();
        txtAnio = new javax.swing.JTextField();
        lblObjetivo = new javax.swing.JLabel();
        cmbObjetivo = new javax.swing.JComboBox<>();
        lblNotas = new javax.swing.JLabel();
        txtNotas = new javax.swing.JTextField();
        btnCrear = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnClonar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnActivar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        btnReabrir = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        scrEvaluaciones = new javax.swing.JScrollPane();
        tblEvaluaciones = new javax.swing.JTable();

        lblTitulo.setText("Paso 2 · Evaluaciones");
        lblNombre.setText("Nombre:");
        lblOrganizacion.setText("Organización:");
        lblResponsable.setText("Responsable:");
        lblFecha.setText("Fecha (aaaa-mm-dd):");
        lblAnio.setText("Año inicial del plan:");
        lblObjetivo.setText("Nivel objetivo:");
        cmbObjetivo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 - Parcial", "2 - Informado sobre riesgos", "3 - Repetible", "4 - Adaptativo" }));
        lblNotas.setText("Notas:");
        btnCrear.setText("Crear evaluación");
        btnCrear.addActionListener(this::btnCrearActionPerformed);
        btnGuardar.setText("Guardar cambios");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        btnClonar.setText("Copiar para nuevo período");
        btnClonar.addActionListener(this::btnClonarActionPerformed);
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);
        btnActivar.setText("Usar esta evaluación");
        btnActivar.addActionListener(this::btnActivarActionPerformed);
        btnCerrar.setText("Cerrar evaluación");
        btnCerrar.addActionListener(this::btnCerrarActionPerformed);
        btnReabrir.setText("Reabrir");
        btnReabrir.addActionListener(this::btnReabrirActionPerformed);
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);
        scrEvaluaciones.setViewportView(tblEvaluaciones);
        tblEvaluaciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N.º", "Nombre", "Organización", "Responsable", "Fecha", "Año inicial", "Nivel objetivo", "Estado", "Avance (%)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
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
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAnio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNotas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtResponsable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtAnio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNotas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblOrganizacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtOrganizacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtFecha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbObjetivo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnCrear, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnClonar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnActivar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnReabrir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(scrEvaluaciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblOrganizacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtOrganizacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAnio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtAnio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblNotas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtNotas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCrear, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClonar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActivar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReabrir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(scrEvaluaciones, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addGap(18, 18, 18))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        try {
            int id = servicio.crear(leer());
            Sesion.setEvaluacionId(id);
            FrmPrincipal.instancia().recargarEvaluaciones();
            limpiar();
            recargar();
            Mensajes.info(this, "Evaluación creada con sus 106 controles y marcada como activa.\nSiguiente paso: 3 · Evaluar controles.");
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try {
            Evaluacion e = leer();
            e.setIdEvaluacion(exigirFila());
            servicio.actualizar(e);
            FrmPrincipal.instancia().recargarEvaluaciones();
            recargar();
            Mensajes.info(this, "Cambios guardados.");
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnClonarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClonarActionPerformed
        try {
            int id = exigirFila();
            String nombre = Mensajes.pedir(this, "Nombre de la nueva evaluación (copia con los mismos resultados):", "Copia de " + txtNombre.getText().trim());
            if (nombre == null) return;
            int anio = Integer.parseInt(txtAnio.getText().trim()) + 1;
            int nuevo = servicio.clonar(id, nombre, LocalDate.now(), anio);
            Sesion.setEvaluacionId(nuevo);
            FrmPrincipal.instancia().recargarEvaluaciones();
            recargar();
            Mensajes.info(this, "Copia creada y marcada como activa. Actualice los niveles que hayan cambiado y luego compare ambas evaluaciones (paso 7).");
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnClonarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActivarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActivarActionPerformed
        try {
            Sesion.setEvaluacionId(exigirFila());
            FrmPrincipal.instancia().recargarEvaluaciones();
            Mensajes.info(this, "Evaluación activa: " + txtNombre.getText().trim());
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnActivarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        try {
            int id = exigirFila();
            if (!Mensajes.confirmar(this, "Al cerrar la evaluación ya no se podrá modificar.\n¿Desea cerrarla?")) return;
            servicio.cerrar(id);
            FrmPrincipal.instancia().recargarEvaluaciones();
            recargar();
            Mensajes.info(this, "Evaluación cerrada.");
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void btnReabrirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReabrirActionPerformed
        try {
            int id = exigirFila();
            if (!Mensajes.confirmar(this, "¿Reabrir la evaluación para poder modificarla?")) return;
            servicio.reabrir(id);
            FrmPrincipal.instancia().recargarEvaluaciones();
            recargar();
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnReabrirActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {
            int id = exigirFila();
            if (!Mensajes.confirmar(this, "Se eliminará la evaluación con todos sus resultados.\nEsta acción no se puede deshacer. ¿Continuar?")) return;
            servicio.eliminar(id);
            FrmPrincipal.instancia().recargarEvaluaciones();
            limpiar();
            recargar();
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    @Override public void recargar() {
        try {
            Integer previa = Tablas.idSeleccionado(tblEvaluaciones);
            Tablas.llenar(tblEvaluaciones, servicio.consultas().evaluaciones());
            if (previa != null) Tablas.seleccionarId(tblEvaluaciones, previa);
            boolean evalua = Sesion.getUsuario().getRol().puedeEvaluar();
            boolean admin = Sesion.getUsuario().getRol().puedeAdministrar();
            btnCrear.setEnabled(evalua);
            btnGuardar.setEnabled(evalua);
            btnClonar.setEnabled(evalua);
            btnCerrar.setEnabled(evalua);
            btnReabrir.setEnabled(admin);
            btnEliminar.setEnabled(admin);
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }

    private int exigirFila() {
        Integer id = Tablas.idSeleccionado(tblEvaluaciones);
        if (id == null) throw new ValidacionException("Seleccione una evaluación de la tabla");
        return id;
    }

    private Evaluacion leer() {
        Evaluacion e = new Evaluacion();
        e.setNombre(txtNombre.getText().trim());
        e.setOrganizacion(txtOrganizacion.getText().trim());
        e.setResponsable(txtResponsable.getText().trim());
        try {
            e.setFecha(LocalDate.parse(txtFecha.getText().trim()));
        } catch (DateTimeParseException ex) {
            throw new ValidacionException("La fecha debe tener el formato aaaa-mm-dd, por ejemplo 2026-11-15");
        }
        try {
            e.setAnioInicio(Integer.parseInt(txtAnio.getText().trim()));
        } catch (NumberFormatException ex) {
            throw new ValidacionException("El año inicial debe ser un número, por ejemplo 2026");
        }
        e.setTierObjetivo(cmbObjetivo.getSelectedIndex() + 1);
        e.setNotas(txtNotas.getText().trim());
        return e;
    }

    private void limpiar() {
        txtNombre.setText("");
        txtOrganizacion.setText("");
        txtResponsable.setText("");
        txtNotas.setText("");
        tblEvaluaciones.clearSelection();
    }

    private void llenarDesdeSeleccion() {
        Integer id = Tablas.idSeleccionado(tblEvaluaciones);
        if (id == null) return;
        try {
            Evaluacion e = servicio.obtener(id);
            txtNombre.setText(e.getNombre());
            txtOrganizacion.setText(e.getOrganizacion());
            txtResponsable.setText(e.getResponsable());
            txtFecha.setText(e.getFecha().toString());
            txtAnio.setText(String.valueOf(e.getAnioInicio()));
            cmbObjetivo.setSelectedIndex(e.getTierObjetivo() - 1);
            txtNotas.setText(e.getNotas() == null ? "" : e.getNotas());
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JLabel lblOrganizacion;
    private javax.swing.JTextField txtOrganizacion;
    private javax.swing.JLabel lblResponsable;
    private javax.swing.JTextField txtResponsable;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JLabel lblAnio;
    private javax.swing.JTextField txtAnio;
    private javax.swing.JLabel lblObjetivo;
    private javax.swing.JComboBox<String> cmbObjetivo;
    private javax.swing.JLabel lblNotas;
    private javax.swing.JTextField txtNotas;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnClonar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnActivar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnReabrir;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JScrollPane scrEvaluaciones;
    private javax.swing.JTable tblEvaluaciones;
    // End of variables declaration//GEN-END:variables
}
