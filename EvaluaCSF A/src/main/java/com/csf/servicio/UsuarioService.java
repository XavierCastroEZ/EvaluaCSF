package com.csf.servicio;

import com.csf.dao.UsuarioDAO;
import com.csf.modelo.Usuario;
import com.csf.util.NegocioException;

public class UsuarioService {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public void crear(Usuario u, String clave) throws NegocioException {
        Sesion.exigirAdministrador();
        usuarioDAO.insertar(u, clave);
    }

    /** No permite quedarse sin administradores ni desactivarse a uno mismo. */
    public void actualizar(Usuario u, String claveNueva) throws NegocioException {
        Sesion.exigirAdministrador();
        var actual = usuarioDAO.buscar(u.getIdUsuario()).orElseThrow(() -> new NegocioException("El usuario no existe"));
        boolean dejaDeSerAdminActivo = actual.getRol().puedeAdministrar() && actual.isActivo() && (!u.getRol().puedeAdministrar() || !u.isActivo());
        if (dejaDeSerAdminActivo && usuarioDAO.administradoresActivos() <= 1)
            throw new NegocioException("Debe quedar al menos un administrador activo");
        if (u.getIdUsuario() == Sesion.getUsuario().getIdUsuario() && !u.isActivo())
            throw new NegocioException("No puede desactivar su propio usuario");
        usuarioDAO.actualizar(u);
        if (claveNueva != null && !claveNueva.isEmpty()) usuarioDAO.cambiarClave(u.getIdUsuario(), claveNueva);
    }
}
