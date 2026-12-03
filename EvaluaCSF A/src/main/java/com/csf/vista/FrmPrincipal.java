package com.csf.vista;

import com.csf.dao.ConsultaDAO;
import com.csf.modelo.Opcion;
import com.csf.servicio.AutenticacionService;
import com.csf.servicio.Sesion;
import java.awt.Color;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * Ventana principal: menú numerado por pasos, evaluación activa y contenido.
 */
public class FrmPrincipal extends javax.swing.JFrame {

    public FrmPrincipal() {
        initComponents();
        instancia = this;
        botones.put("inicio", btnInicio);
        botones.put("evaluaciones", btnEvaluaciones);
        botones.put("evaluar", btnEvaluar);
        botones.put("resumen", btnResumen);
        botones.put("plan", btnPlan);
        botones.put("presupuesto", btnPresupuesto);
        botones.put("comparar", btnComparar);
        botones.put("niveles", btnNiveles);
        botones.put("usuarios", btnUsuarios);
        botones.put("bitacora", btnBitacora);
        Tema.panel(pnlSuperior);
        pnlMenu.setBackground(Tema.OSCURO);
        pnlContenido.setBackground(Tema.FONDO);
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setFont(lblLogo.getFont().deriveFont(java.awt.Font.BOLD, 22f));
        lblSubLogo.setForeground(Tema.CLARO);
        for (JButton b : botones.values()) estiloMenu(b);
        estiloMenu(btnSalir);
        lblUsuarioActual.setText(Sesion.getUsuario().getNombre() + "  (" + Sesion.getUsuario().getRol() + ")");
        boolean admin = Sesion.getUsuario().getRol().puedeAdministrar();
        btnUsuarios.setEnabled(admin);
        btnBitacora.setEnabled(admin);
        setSize(1320, 820);
        setLocationRelativeTo(null);
        recargarEvaluaciones();
        ir("inicio");
    }

    private static FrmPrincipal instancia;
    private final java.util.Map<String, JButton> botones = new java.util.LinkedHashMap<>();
    private final java.util.Map<String, JPanel> pantallas = new java.util.HashMap<>();
    private final ConsultaDAO consultaDAO = new ConsultaDAO();
    private boolean cargando = false;
    private JPanel actual;
    private String claveActual = "";

    /** Acceso a la ventana principal desde las demás pantallas. */
    public static FrmPrincipal instancia() { return instancia; }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMenu = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblSubLogo = new javax.swing.JLabel();
        btnInicio = new javax.swing.JButton();
        btnEvaluaciones = new javax.swing.JButton();
        btnEvaluar = new javax.swing.JButton();
        btnResumen = new javax.swing.JButton();
        btnPlan = new javax.swing.JButton();
        btnPresupuesto = new javax.swing.JButton();
        btnComparar = new javax.swing.JButton();
        btnNiveles = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        btnBitacora = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        pnlSuperior = new javax.swing.JPanel();
        lblEvaluacion = new javax.swing.JLabel();
        cmbEvaluacionActiva = new javax.swing.JComboBox<>();
        lblUsuarioActual = new javax.swing.JLabel();
        pnlContenido = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("EvaluaCSF · Evaluación NIST CSF 2.0");
        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSubLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnInicio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEvaluaciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEvaluar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnResumen, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnPlan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnPresupuesto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnComparar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNiveles, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBitacora, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(14, 14, 14))
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(lblSubLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(btnInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(btnEvaluaciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(btnEvaluar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(btnResumen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(btnPlan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(btnPresupuesto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(btnComparar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(btnNiveles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(btnUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(btnBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );
        lblLogo.setText("EvaluaCSF");
        lblSubLogo.setText("NIST CSF 2.0");
        btnInicio.setText("1   Inicio");
        btnInicio.addActionListener(this::btnInicioActionPerformed);
        btnEvaluaciones.setText("2   Evaluaciones");
        btnEvaluaciones.addActionListener(this::btnEvaluacionesActionPerformed);
        btnEvaluar.setText("3   Evaluar controles");
        btnEvaluar.addActionListener(this::btnEvaluarActionPerformed);
        btnResumen.setText("4   Resumen y gráficos");
        btnResumen.addActionListener(this::btnResumenActionPerformed);
        btnPlan.setText("5   Plan de acción");
        btnPlan.addActionListener(this::btnPlanActionPerformed);
        btnPresupuesto.setText("6   Presupuesto");
        btnPresupuesto.addActionListener(this::btnPresupuestoActionPerformed);
        btnComparar.setText("7   Comparar");
        btnComparar.addActionListener(this::btnCompararActionPerformed);
        btnNiveles.setText("8   Niveles de madurez");
        btnNiveles.addActionListener(this::btnNivelesActionPerformed);
        btnUsuarios.setText("9   Usuarios");
        btnUsuarios.addActionListener(this::btnUsuariosActionPerformed);
        btnBitacora.setText("10  Bitácora");
        btnBitacora.addActionListener(this::btnBitacoraActionPerformed);
        btnSalir.setText("Cerrar sesión");
        btnSalir.addActionListener(this::btnSalirActionPerformed);
        javax.swing.GroupLayout pnlSuperiorLayout = new javax.swing.GroupLayout(pnlSuperior);
        pnlSuperior.setLayout(pnlSuperiorLayout);
        pnlSuperiorLayout.setHorizontalGroup(
            pnlSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSuperiorLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblEvaluacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(cmbEvaluacionActiva, 200, 380, 560)
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblUsuarioActual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );
        pnlSuperiorLayout.setVerticalGroup(
            pnlSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSuperiorLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEvaluacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbEvaluacionActiva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblUsuarioActual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10))
        );
        lblEvaluacion.setText("Evaluación activa:");
        cmbEvaluacionActiva.addActionListener(this::cmbEvaluacionActivaActionPerformed);
        lblUsuarioActual.setText("Usuario");
        pnlContenido.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlSuperior, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlContenido, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlSuperior, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(pnlContenido, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInicioActionPerformed
        ir("inicio");
    }//GEN-LAST:event_btnInicioActionPerformed

    private void btnEvaluacionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEvaluacionesActionPerformed
        ir("evaluaciones");
    }//GEN-LAST:event_btnEvaluacionesActionPerformed

    private void btnEvaluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEvaluarActionPerformed
        ir("evaluar");
    }//GEN-LAST:event_btnEvaluarActionPerformed

    private void btnResumenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResumenActionPerformed
        ir("resumen");
    }//GEN-LAST:event_btnResumenActionPerformed

    private void btnPlanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlanActionPerformed
        ir("plan");
    }//GEN-LAST:event_btnPlanActionPerformed

    private void btnPresupuestoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPresupuestoActionPerformed
        ir("presupuesto");
    }//GEN-LAST:event_btnPresupuestoActionPerformed

    private void btnCompararActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCompararActionPerformed
        ir("comparar");
    }//GEN-LAST:event_btnCompararActionPerformed

    private void btnNivelesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNivelesActionPerformed
        ir("niveles");
    }//GEN-LAST:event_btnNivelesActionPerformed

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        ir("usuarios");
    }//GEN-LAST:event_btnUsuariosActionPerformed

    private void btnBitacoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBitacoraActionPerformed
        ir("bitacora");
    }//GEN-LAST:event_btnBitacoraActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        if (!Mensajes.confirmar(this, "¿Desea cerrar la sesión?")) return;
        new AutenticacionService().cerrarSesion();
        dispose();
        new FrmLogin().setVisible(true);
    }//GEN-LAST:event_btnSalirActionPerformed

    private void cmbEvaluacionActivaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEvaluacionActivaActionPerformed
        if (cargando) return;
        Object o = cmbEvaluacionActiva.getSelectedItem();
        if (o instanceof Opcion op) {
            Sesion.setEvaluacionId(op.id());
            recargarActual();
        }
    }//GEN-LAST:event_cmbEvaluacionActivaActionPerformed

    private void estiloMenu(JButton b) {
        b.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        b.setForeground(Tema.CLARO);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setBackground(Tema.OSCURO);
        b.setBorder(javax.swing.BorderFactory.createEmptyBorder(9, 16, 9, 8));
        b.setFont(b.getFont().deriveFont(13f));
        // Resalta el botón al pasar el mouse (si no es la pantalla actual)
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) {
                if (b.isEnabled() && !esActual(b)) b.setBackground(Tema.HOVER);
            }
            @Override public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(esActual(b) ? Tema.SELECCION : Tema.OSCURO);
            }
        });
    }

    private boolean esActual(JButton b) { return botones.get(claveActual) == b; }

    private JPanel crear(String clave) {
        return switch (clave) {
            case "inicio" -> new FrmInicio();
            case "evaluaciones" -> new FrmEvaluaciones();
            case "evaluar" -> new FrmEvaluar();
            case "resumen" -> new FrmResumen();
            case "plan" -> new FrmPlanAccion();
            case "presupuesto" -> new FrmPresupuesto();
            case "comparar" -> new FrmComparar();
            case "niveles" -> new FrmNiveles();
            case "usuarios" -> new FrmUsuarios();
            default -> new FrmBitacora();
        };
    }

    /** Muestra la pantalla pedida (la crea la primera vez) y la recarga con los datos actuales. */
    public void ir(String clave) {
        claveActual = clave;
        actual = pantallas.computeIfAbsent(clave, this::crear);
        pnlContenido.removeAll();
        pnlContenido.add(actual, java.awt.BorderLayout.CENTER);
        pnlContenido.revalidate();
        pnlContenido.repaint();
        for (var e : botones.entrySet()) {
            boolean sel = e.getKey().equals(clave);
            e.getValue().setBackground(sel ? Tema.SELECCION : Tema.OSCURO);
            e.getValue().setForeground(sel ? Color.WHITE : Tema.CLARO);
        }
        recargarActual();
    }

    public void recargarActual() {
        if (actual instanceof Recargable r) r.recargar();
    }

    /** Vuelve a llenar la lista «Evaluación activa» (después de crear, copiar o eliminar). */
    public void recargarEvaluaciones() {
        cargando = true;
        try {
            List<Opcion> lista = consultaDAO.opcionesEvaluaciones();
            javax.swing.DefaultComboBoxModel<Opcion> m = new javax.swing.DefaultComboBoxModel<>();
            Opcion elegida = null;
            for (Opcion o : lista) {
                m.addElement(o);
                if (Sesion.getEvaluacionId() != null && o.id() == Sesion.getEvaluacionId()) elegida = o;
            }
            if (elegida == null && !lista.isEmpty()) {
                elegida = lista.get(0);
                Sesion.setEvaluacionId(elegida.id());
            }
            if (lista.isEmpty()) Sesion.setEvaluacionId(null);
            cmbEvaluacionActiva.setModel(m);
            if (elegida != null) cmbEvaluacionActiva.setSelectedItem(elegida);
        } catch (Exception ex) {
            Mensajes.error(this, ex);
        } finally {
            cargando = false;
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblSubLogo;
    private javax.swing.JButton btnInicio;
    private javax.swing.JButton btnEvaluaciones;
    private javax.swing.JButton btnEvaluar;
    private javax.swing.JButton btnResumen;
    private javax.swing.JButton btnPlan;
    private javax.swing.JButton btnPresupuesto;
    private javax.swing.JButton btnComparar;
    private javax.swing.JButton btnNiveles;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JButton btnBitacora;
    private javax.swing.JButton btnSalir;
    private javax.swing.JPanel pnlSuperior;
    private javax.swing.JLabel lblEvaluacion;
    private javax.swing.JComboBox<com.csf.modelo.Opcion> cmbEvaluacionActiva;
    private javax.swing.JLabel lblUsuarioActual;
    private javax.swing.JPanel pnlContenido;
    // End of variables declaration//GEN-END:variables
}
