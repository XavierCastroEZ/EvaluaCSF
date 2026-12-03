package com.csf;

import com.csf.conexion.ConexionDB;
import com.csf.vista.FrmLogin;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Clase principal: configura el aspecto, comprueba la conexión y abre el inicio de sesión. */
public class CsfEvalua {

    public static void main(String[] args) {
        java.util.Locale.setDefault(new java.util.Locale("es", "HN"));
        FlatLightLaf.setup();
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
        UIManager.put("OptionPane.cancelButtonText", "Cancelar");
        UIManager.put("OptionPane.okButtonText", "Aceptar");
        UIManager.put("OptionPane.titleText", "Seleccione una opción");
        UIManager.put("OptionPane.inputDialogTitle", "Entrada de datos");
        UIManager.put("OptionPane.messageDialogTitle", "Mensaje");
        UIManager.put("FileChooser.saveButtonText", "Guardar");
        UIManager.put("FileChooser.cancelButtonText", "Cancelar");
        UIManager.put("Component.arc", 8);
        UIManager.put("Button.arc", 8);
        UIManager.put("TableHeader.font", UIManager.getFont("Label.font").deriveFont(java.awt.Font.BOLD));
        UIManager.put("TableHeader.background", new java.awt.Color(0xEDEEF0));

        String error = ConexionDB.probar();
        if (error != null) {
            JOptionPane.showMessageDialog(null, error, "Sin conexión a la base de datos", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
        SwingUtilities.invokeLater(() -> new FrmLogin().setVisible(true));
    }
}
