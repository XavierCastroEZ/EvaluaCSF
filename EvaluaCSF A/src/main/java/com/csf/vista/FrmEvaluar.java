package com.csf.vista;

import com.csf.dao.CatalogoDAO;
import com.csf.modelo.NivelMadurez;
import com.csf.modelo.Opcion;
import com.csf.modelo.ResultadoControl;
import com.csf.modelo.Tier;
import com.csf.servicio.EvaluacionService;
import com.csf.servicio.ResultadoService;
import com.csf.servicio.Sesion;
import com.csf.util.Formato;
import com.csf.util.Tabla;
import com.csf.util.ValidacionException;
import java.awt.Color;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JComponent;

/**
 * Evaluación de los 106 controles: niveles, prioridad, responsable y acción; el puntaje se calcula al instante.
 */
public class FrmEvaluar extends javax.swing.JPanel implements Recargable {

    public FrmEvaluar() {
        initComponents();
        Tema.panel(this);
        Tema.titulo(lblTitulo);
        Tema.tabla(tblControles);
        Tema.primario(btnGuardar);
        Tema.normal(btnAnterior);
        Tema.normal(btnSiguiente);
        Tema.destacado(lblPuntaje, 15f);
        txtDescripcion.setBackground(new Color(0xF9FAFB));
        try {
            cargarCatalogos();
            Tablas.configurarNiveles(cmbProceso);
            Tablas.configurarNiveles(cmbPolitica);
            Tablas.configurarNiveles(cmbDocumentacion);
            Tablas.configurarNiveles(cmbAutomatizacion);
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
        tblControles.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) alSeleccionar();
        });
        cargando = false;
        recargar();
    }

    private final ResultadoService servicio = new ResultadoService();
    private final CatalogoDAO catalogo = new CatalogoDAO();
    private boolean cargando = true;
    private ResultadoControl actual;
    private boolean soloLectura;

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblFuncion = new javax.swing.JLabel();
        cmbFuncion = new javax.swing.JComboBox<>();
        lblCategoria = new javax.swing.JLabel();
        cmbCategoria = new javax.swing.JComboBox<>();
        lblVista = new javax.swing.JLabel();
        cmbVista = new javax.swing.JComboBox<>();
        scrControles = new javax.swing.JScrollPane();
        tblControles = new javax.swing.JTable();
        scrDescripcion = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        lblProceso = new javax.swing.JLabel();
        cmbProceso = new javax.swing.JComboBox<>();
        lblPolitica = new javax.swing.JLabel();
        cmbPolitica = new javax.swing.JComboBox<>();
        lblDocumentacion = new javax.swing.JLabel();
        cmbDocumentacion = new javax.swing.JComboBox<>();
        lblAutomatizacion = new javax.swing.JLabel();
        cmbAutomatizacion = new javax.swing.JComboBox<>();
        lblPrioridad = new javax.swing.JLabel();
        cmbPrioridad = new javax.swing.JComboBox<>();
        lblResponsable = new javax.swing.JLabel();
        txtResponsable = new javax.swing.JTextField();
        lblServicio = new javax.swing.JLabel();
        txtServicio = new javax.swing.JTextField();
        lblAccion = new javax.swing.JLabel();
        txtAccion = new javax.swing.JTextField();
        lblNotas = new javax.swing.JLabel();
        txtNotas = new javax.swing.JTextField();
        lblPuntaje = new javax.swing.JLabel();
        btnAnterior = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnSiguiente = new javax.swing.JButton();

        lblTitulo.setText("Paso 3 · Evaluar controles");
        lblFuncion.setText("Función:");
        cmbFuncion.addActionListener(this::cmbFuncionActionPerformed);
        lblCategoria.setText("Categoría:");
        cmbCategoria.addActionListener(this::cmbCategoriaActionPerformed);
        lblVista.setText("Mostrar:");
        cmbVista.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Pendientes", "Evaluados" }));
        cmbVista.addActionListener(this::cmbVistaActionPerformed);
        scrControles.setViewportView(tblControles);
        tblControles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N.º", "Código", "Control", "Puntaje", "Nivel", "Prioridad", "Evaluado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrDescripcion.setViewportView(txtDescripcion);
        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(3);
        txtDescripcion.setEditable(false);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        lblProceso.setText("Proceso:");
        cmbProceso.addItemListener(this::cmbProcesoItemStateChanged);
        lblPolitica.setText("Política:");
        cmbPolitica.addItemListener(this::cmbPoliticaItemStateChanged);
        lblDocumentacion.setText("Documentación:");
        cmbDocumentacion.addItemListener(this::cmbDocumentacionItemStateChanged);
        lblAutomatizacion.setText("Automatización:");
        cmbAutomatizacion.addItemListener(this::cmbAutomatizacionItemStateChanged);
        lblPrioridad.setText("Prioridad (0 a 10):");
        cmbPrioridad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10" }));
        lblResponsable.setText("Responsable del control:");
        lblServicio.setText("Servicios o herramientas:");
        lblAccion.setText("Acción a realizar:");
        lblNotas.setText("Notas:");
        lblPuntaje.setText(" ");
        btnAnterior.setText("‹ Anterior");
        btnAnterior.addActionListener(this::btnAnteriorActionPerformed);
        btnGuardar.setText("Guardar y pasar al siguiente");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        btnSiguiente.setText("Siguiente pendiente ›");
        btnSiguiente.addActionListener(this::btnSiguienteActionPerformed);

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
                            .addComponent(lblFuncion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbFuncion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbCategoria, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblVista, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbVista, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(scrControles, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scrDescripcion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblProceso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblDocumentacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblServicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNotas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbProceso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbDocumentacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbPrioridad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtServicio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNotas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPolitica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAutomatizacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbPolitica, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbAutomatizacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtResponsable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtAccion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(lblPuntaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAnterior, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblFuncion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbFuncion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblVista, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbVista, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(8, 8, 8)
                .addComponent(scrControles, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(scrDescripcion, 60, 64, 64)
                .addGap(8, 8, 8)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblProceso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbProceso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblPolitica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbPolitica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblDocumentacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbDocumentacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblAutomatizacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbAutomatizacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblServicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtServicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblAccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtAccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblNotas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtNotas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(8, 8, 8)
                .addComponent(lblPuntaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAnterior, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbFuncionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFuncionActionPerformed
        try {
            if (cargando) return;
            cargarCategorias();
            cargarTabla();
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_cmbFuncionActionPerformed

    private void cmbCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCategoriaActionPerformed
        try {
            if (cargando) return;
            cargarTabla();
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_cmbCategoriaActionPerformed

    private void cmbVistaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbVistaActionPerformed
        try {
            if (cargando) return;
            cargarTabla();
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_cmbVistaActionPerformed

    private void cmbProcesoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbProcesoItemStateChanged
        actualizarPuntaje();
    }//GEN-LAST:event_cmbProcesoItemStateChanged

    private void cmbPoliticaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbPoliticaItemStateChanged
        actualizarPuntaje();
    }//GEN-LAST:event_cmbPoliticaItemStateChanged

    private void cmbDocumentacionItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbDocumentacionItemStateChanged
        actualizarPuntaje();
    }//GEN-LAST:event_cmbDocumentacionItemStateChanged

    private void cmbAutomatizacionItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbAutomatizacionItemStateChanged
        actualizarPuntaje();
    }//GEN-LAST:event_cmbAutomatizacionItemStateChanged

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        int i = tblControles.getSelectedRow() - 1;
        if (i >= 0) {
            tblControles.setRowSelectionInterval(i, i);
            tblControles.scrollRectToVisible(tblControles.getCellRect(i, 0, true));
        }
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try {
            if (actual == null) throw new ValidacionException("Seleccione un control de la tabla");
            actual.setIdProceso(((NivelMadurez) cmbProceso.getSelectedItem()).getIdNivel());
            actual.setIdPolitica(((NivelMadurez) cmbPolitica.getSelectedItem()).getIdNivel());
            actual.setIdDocumentacion(((NivelMadurez) cmbDocumentacion.getSelectedItem()).getIdNivel());
            actual.setIdAutomatizacion(((NivelMadurez) cmbAutomatizacion.getSelectedItem()).getIdNivel());
            actual.setPrioridad(cmbPrioridad.getSelectedIndex());
            actual.setResponsable(txtResponsable.getText().trim());
            actual.setServicio(txtServicio.getText().trim());
            actual.setAccion(txtAccion.getText().trim());
            actual.setNotas(txtNotas.getText().trim());
            servicio.guardarEvaluacion(actual);
            int fila = tblControles.getSelectedRow();
            cargarTabla();
            int destino = "Pendientes".equals(cmbVista.getSelectedItem()) ? fila : fila + 1;
            if (destino < tblControles.getRowCount()) tblControles.setRowSelectionInterval(destino, destino);
            else Mensajes.info(this, "No hay más controles en esta lista.");
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnSiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiguienteActionPerformed
        try {
            int n = tblControles.getRowCount();
            int desde = tblControles.getSelectedRow();
            for (int k = 1; k <= n; k++) {
                int i = (desde + k) % n;
                Object ev = tblControles.getModel().getValueAt(tblControles.convertRowIndexToModel(i), 6);
                if (Boolean.FALSE.equals(ev)) {
                    tblControles.setRowSelectionInterval(i, i);
                    tblControles.scrollRectToVisible(tblControles.getCellRect(i, 0, true));
                    return;
                }
            }
            Mensajes.info(this, "¡No quedan controles pendientes en esta lista!");
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }//GEN-LAST:event_btnSiguienteActionPerformed

    private void cargarCatalogos() throws Exception {
        cmbProceso.setModel(new DefaultComboBoxModel<>(catalogo.niveles("Proceso").toArray(new NivelMadurez[0])));
        cmbPolitica.setModel(new DefaultComboBoxModel<>(catalogo.niveles("Política").toArray(new NivelMadurez[0])));
        cmbDocumentacion.setModel(new DefaultComboBoxModel<>(catalogo.niveles("Documentación").toArray(new NivelMadurez[0])));
        cmbAutomatizacion.setModel(new DefaultComboBoxModel<>(catalogo.niveles("Automatización").toArray(new NivelMadurez[0])));
        DefaultComboBoxModel<Opcion> mf = new DefaultComboBoxModel<>();
        mf.addElement(new Opcion(0, "Todas las funciones"));
        for (Opcion o : catalogo.funciones()) mf.addElement(o);
        cmbFuncion.setModel(mf);
        cargarCategorias();
    }

    private void cargarCategorias() throws Exception {
        Opcion f = (Opcion) cmbFuncion.getSelectedItem();
        DefaultComboBoxModel<Opcion> m = new DefaultComboBoxModel<>();
        m.addElement(new Opcion(0, "Todas las categorías"));
        if (f != null && f.id() != 0) for (Opcion o : catalogo.categorias(f.id())) m.addElement(o);
        boolean antes = cargando;
        cargando = true;
        cmbCategoria.setModel(m);
        cargando = antes;
    }

    @Override public void recargar() {
        try {
            int id = Sesion.evaluacionActiva();
            soloLectura = new EvaluacionService().obtener(id).estaCerrada() || !Sesion.getUsuario().getRol().puedeEvaluar();
            cargarTabla();
            aplicarModo();
        } catch (Exception ex) {
            Tablas.llenar(tblControles, new Tabla(new String[]{"id", "codigo", "control", "puntaje", "tier", "prioridad", "evaluado"}, List.of()));
            Mensajes.error(this, ex);
        }
    }

    private void cargarTabla() throws Exception {
        int id = Sesion.evaluacionActiva();
        Opcion f = (Opcion) cmbFuncion.getSelectedItem();
        Opcion c = (Opcion) cmbCategoria.getSelectedItem();
        Integer previo = Tablas.idSeleccionado(tblControles);
        boolean antes = cargando;
        cargando = true;
        Tablas.llenar(tblControles, servicio.dao().listar(id, f == null || f.id() == 0 ? null : f.id(),
                c == null || c.id() == 0 ? null : c.id(), (String) cmbVista.getSelectedItem()));
        cargando = antes;
        if (previo == null || !Tablas.seleccionarId(tblControles, previo)) {
            if (tblControles.getRowCount() > 0) tblControles.setRowSelectionInterval(0, 0);
        }
        alSeleccionar();
    }

    private void aplicarModo() {
        JComponent[] campos = {cmbProceso, cmbPolitica, cmbDocumentacion, cmbAutomatizacion, cmbPrioridad, txtResponsable, txtServicio, txtAccion, txtNotas, btnGuardar};
        for (JComponent c : campos) c.setEnabled(!soloLectura);
        lblTitulo.setText(soloLectura ? "Paso 3 · Evaluar controles (solo lectura)" : "Paso 3 · Evaluar controles");
    }

    private void alSeleccionar() {
        if (cargando) return;
        Integer id = Tablas.idSeleccionado(tblControles);
        if (id == null) {
            actual = null;
            return;
        }
        try {
            actual = servicio.dao().cargar(id);
            mostrarActual();
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        }
    }

    private static String nz(String s) { return s == null ? "" : s; }

    private static void elegir(JComboBox<NivelMadurez> c, int idNivel) {
        for (int i = 0; i < c.getItemCount(); i++) if (c.getItemAt(i).getIdNivel() == idNivel) { c.setSelectedIndex(i); return; }
    }

    private void mostrarActual() {
        boolean antes = cargando;
        cargando = true;
        txtDescripcion.setText(actual.getCodigo() + " — " + actual.getDescripcion());
        txtDescripcion.setCaretPosition(0);
        elegir(cmbProceso, actual.getIdProceso());
        elegir(cmbPolitica, actual.getIdPolitica());
        elegir(cmbDocumentacion, actual.getIdDocumentacion());
        elegir(cmbAutomatizacion, actual.getIdAutomatizacion());
        cmbPrioridad.setSelectedIndex(Math.max(0, Math.min(10, actual.getPrioridad())));
        txtResponsable.setText(nz(actual.getResponsable()));
        txtServicio.setText(nz(actual.getServicio()));
        txtAccion.setText(nz(actual.getAccion()));
        txtNotas.setText(nz(actual.getNotas()));
        cargando = antes;
        actualizarPuntaje();
    }

    /** Puntaje en vivo: suma de los cuatro niveles elegidos (mismas reglas de la plantilla). */
    private void actualizarPuntaje() {
        NivelMadurez a = (NivelMadurez) cmbProceso.getSelectedItem();
        NivelMadurez b = (NivelMadurez) cmbPolitica.getSelectedItem();
        NivelMadurez c = (NivelMadurez) cmbDocumentacion.getSelectedItem();
        NivelMadurez d = (NivelMadurez) cmbAutomatizacion.getSelectedItem();
        if (a == null || b == null || c == null || d == null) return;
        double p = servicio.puntaje(a, b, c, d);
        Tier t = servicio.nivel(p);
        lblPuntaje.setText(String.format("Puntaje de este control: %s   ·   Nivel %s", Formato.porcentaje(p), t));
        lblPuntaje.setForeground(p > 0.8 ? new Color(0x2E7D32) : p > 0.5 ? new Color(0x558B2F) : p > 0.2 ? new Color(0xB26A00) : new Color(0xC62828));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblFuncion;
    private javax.swing.JComboBox<com.csf.modelo.Opcion> cmbFuncion;
    private javax.swing.JLabel lblCategoria;
    private javax.swing.JComboBox<com.csf.modelo.Opcion> cmbCategoria;
    private javax.swing.JLabel lblVista;
    private javax.swing.JComboBox<String> cmbVista;
    private javax.swing.JScrollPane scrControles;
    private javax.swing.JTable tblControles;
    private javax.swing.JScrollPane scrDescripcion;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JLabel lblProceso;
    private javax.swing.JComboBox<com.csf.modelo.NivelMadurez> cmbProceso;
    private javax.swing.JLabel lblPolitica;
    private javax.swing.JComboBox<com.csf.modelo.NivelMadurez> cmbPolitica;
    private javax.swing.JLabel lblDocumentacion;
    private javax.swing.JComboBox<com.csf.modelo.NivelMadurez> cmbDocumentacion;
    private javax.swing.JLabel lblAutomatizacion;
    private javax.swing.JComboBox<com.csf.modelo.NivelMadurez> cmbAutomatizacion;
    private javax.swing.JLabel lblPrioridad;
    private javax.swing.JComboBox<String> cmbPrioridad;
    private javax.swing.JLabel lblResponsable;
    private javax.swing.JTextField txtResponsable;
    private javax.swing.JLabel lblServicio;
    private javax.swing.JTextField txtServicio;
    private javax.swing.JLabel lblAccion;
    private javax.swing.JTextField txtAccion;
    private javax.swing.JLabel lblNotas;
    private javax.swing.JTextField txtNotas;
    private javax.swing.JLabel lblPuntaje;
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnSiguiente;
    // End of variables declaration//GEN-END:variables
}
