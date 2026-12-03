package com.csf.servicio;

import com.csf.dao.UsuarioDAO;
import com.csf.modelo.Usuario;
import com.csf.util.Db;
import com.csf.util.NegocioException;
import com.csf.util.ValidacionException;

public class AutenticacionService {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    /** Inicia sesión; si los datos no coinciden, el mensaje no revela cuál de los dos falló. */
    public Usuario iniciarSesion(String usuario, String clave) throws NegocioException {
        if (usuario == null || usuario.isBlank() || clave == null || clave.isEmpty())
            throw new ValidacionException("Escriba su usuario y su contraseña");
        Usuario u = usuarioDAO.autenticar(usuario.trim(), clave)
                .orElseThrow(() -> new NegocioException("Usuario o contraseña incorrectos, o usuario inactivo"));
        Sesion.iniciar(u);
        Db.exec("INSERT INTO Auditoria(tabla,operacion,detalle,usuario) VALUES(N'Sesion',N'LOGIN',N'Inicio de sesión',?)", u.getUsuario());
        return u;
    }

    public void cerrarSesion() {
        try {
            Db.exec("INSERT INTO Auditoria(tabla,operacion,detalle,usuario) VALUES(N'Sesion',N'LOGOUT',N'Cierre de sesión',?)", Sesion.nombreUsuario());
        } catch (NegocioException ignorado) {
            // el cierre de sesión no debe fallar por la bitácora
        }
        Sesion.cerrar();
    }
}
