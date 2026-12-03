package com.csf.vista;

import com.csf.modelo.Tier;
import com.csf.util.Formato;
import com.csf.util.Tabla;
import java.awt.Component;
import com.csf.modelo.NivelMadurez;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/** Llena y da formato a las tablas de la interfaz (encabezados en español, Sí/No, fechas, niveles). */
public final class Tablas {
    private Tablas() { }

    private static final DefaultTableCellRenderer CELDA = new DefaultTableCellRenderer() {
        @Override protected void setValue(Object v) {
            setText(Formato.valor(v));
            setHorizontalAlignment(v instanceof Number ? RIGHT : LEFT);
        }

        @Override public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foco, int fila, int col) {
            Component c = super.getTableCellRendererComponent(t, v, sel, foco, fila, col);
            setToolTipText(v == null ? null : Formato.valor(v));
            return c;
        }
    };

    private static final DefaultTableCellRenderer NIVEL = new DefaultTableCellRenderer() {
        @Override protected void setValue(Object v) {
            setText(v instanceof Number n ? Tier.desdeNumero(n.intValue()).toString() : "");
        }
    };

    private static final DefaultTableCellRenderer PORCENTAJE = new DefaultTableCellRenderer() {
        @Override protected void setValue(Object v) {
            setText(v instanceof Number n ? Formato.porcentaje(n.doubleValue()) : "");
            setHorizontalAlignment(RIGHT);
        }
    };

    private static final DefaultTableCellRenderer DIFERENCIA = new DefaultTableCellRenderer() {
        @Override protected void setValue(Object v) {
            setText(v instanceof Number n ? Formato.porcentajeConSigno(n.doubleValue()) : "");
            setHorizontalAlignment(RIGHT);
        }
    };

    /**
     * Lista desplegable de niveles de madurez: cada opción muestra el nombre, los puntos y la descripción del nivel,
     * para elegir según lo que describe. El campo cerrado muestra solo «Nombre (N pts)» y su descripción como ayuda.
     */
    public static void configurarNiveles(JComboBox<NivelMadurez> combo) {
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> l, Object v, int i, boolean sel, boolean foco) {
                super.getListCellRendererComponent(l, v, i, sel, foco);
                if (v instanceof NivelMadurez n) {
                    if (i < 0) {
                        setText(n.toString());
                    } else {
                        setText("<html><body style='width:420px'><b>" + n.getNombre() + "</b> (" + n.getPuntos() + " pts) — " + n.getDescripcion() + "</body></html>");
                        setBorder(BorderFactory.createEmptyBorder(3, 6, 3, 6));
                    }
                }
                return this;
            }
        });
        combo.addItemListener(e -> {
            if (combo.getSelectedItem() instanceof NivelMadurez n) combo.setToolTipText(n.getDescripcion());
        });
        combo.addPopupMenuListener(new PopupMenuListener() {
            @Override public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                SwingUtilities.invokeLater(() -> {
                    Object hijo = combo.getAccessibleContext().getAccessibleChild(0);
                    if (!(hijo instanceof BasicComboPopup popup)) return;
                    for (Component k : popup.getComponents()) {
                        if (k instanceof JScrollPane sp) {
                            Dimension d = sp.getPreferredSize();
                            d.width = Math.max(combo.getWidth(), 500);
                            sp.setPreferredSize(d);
                            popup.setPopupSize(d.width, d.height + 2);
                        }
                    }
                });
            }
            @Override public void popupMenuWillBecomeInvisible(PopupMenuEvent e) { }
            @Override public void popupMenuCanceled(PopupMenuEvent e) { }
        });
    }

    /** Llena la tabla con el resultado de una consulta. Si la primera columna es un id, se oculta. */
    public static void llenar(JTable t, Tabla d) { llenar(t, d, null); }

    public static void llenar(JTable t, Tabla d, String[] encabezados) {
        DefaultTableModel m = new DefaultTableModel(d.columnas(), 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Object[] f : d.filas()) m.addRow(f);
        t.setModel(m);
        t.setDefaultRenderer(Object.class, CELDA);
        for (int i = 0; i < t.getColumnCount(); i++) {
            TableColumn tc = t.getColumnModel().getColumn(i);
            String nombre = d.columnas()[tc.getModelIndex()].toLowerCase();
            tc.setHeaderValue(encabezados != null ? encabezados[tc.getModelIndex()] : Formato.encabezado(nombre));
            if (nombre.equals("tier") || nombre.equals("tier_a") || nombre.equals("tier_b") || nombre.equals("objetivo")) tc.setCellRenderer(NIVEL);
            if (nombre.equals("puntaje") || nombre.equals("puntaje_a") || nombre.equals("puntaje_b") || nombre.equals("puntaje_global")) tc.setCellRenderer(PORCENTAJE);
            if (nombre.equals("diferencia")) tc.setCellRenderer(DIFERENCIA);
            tc.setPreferredWidth(ancho(nombre));
        }
        if (d.columnas().length > 0 && (d.columnas()[0].equalsIgnoreCase("id") || d.columnas()[0].equalsIgnoreCase("resultado_id"))
                && ocultaId(d)) t.removeColumn(t.getColumnModel().getColumn(0));
        if (t.getTableHeader() != null) t.getTableHeader().repaint();
    }

    /** Ancho sugerido por tipo de columna: los textos largos reciben más espacio. */
    private static int ancho(String col) {
        return switch (col) {
            case "control", "descripcion", "detalle" -> 520;
            case "nombre", "organizacion", "responsable", "probabilidad", "impacto", "riesgo", "prioridad_texto" -> 200;
            case "tier", "tier_a", "tier_b", "objetivo" -> 170;
            case "fecha", "estado", "usuario", "rol", "tabla", "operacion", "dimension" -> 110;
            default -> 80;
        };
    }

    private static boolean ocultaId(Tabla d) {
        return d.columnas()[0].equalsIgnoreCase("resultado_id") || d.columnas().length > 2;
    }

    /** Id de la fila seleccionada (primera columna del modelo) o null si no hay selección. */
    public static Integer idSeleccionado(JTable t) {
        int r = t.getSelectedRow();
        if (r < 0) return null;
        Object v = t.getModel().getValueAt(t.convertRowIndexToModel(r), 0);
        return v instanceof Number n ? n.intValue() : null;
    }

    public static Object valorSeleccionado(JTable t, int columnaModelo) {
        int r = t.getSelectedRow();
        return r < 0 ? null : t.getModel().getValueAt(t.convertRowIndexToModel(r), columnaModelo);
    }

    /** Selecciona la fila cuyo id coincide (primera columna). Devuelve true si la encontró. */
    public static boolean seleccionarId(JTable t, int id) {
        for (int i = 0; i < t.getRowCount(); i++) {
            Object v = t.getModel().getValueAt(t.convertRowIndexToModel(i), 0);
            if (v instanceof Number n && n.intValue() == id) {
                t.setRowSelectionInterval(i, i);
                t.scrollRectToVisible(t.getCellRect(i, 0, true));
                return true;
            }
        }
        return false;
    }
}
