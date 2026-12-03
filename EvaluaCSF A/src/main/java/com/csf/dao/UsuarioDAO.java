package com.csf.dao;

import com.csf.modelo.Rol;
import com.csf.modelo.Usuario;
import com.csf.util.Db;
import com.csf.util.NegocioException;
import com.csf.util.Seguridad;
import java.util.Optional;

public class UsuarioDAO extends BaseDAO<Usuario> {
    @Override protected String tabla() { return "Usuarios"; }

    @Override protected Db.Mapper<Usuario> mapper() {
        return rs -> new Usuario(rs.getInt("id"), rs.getString("usuario"), rs.getString("nombre"),
                Rol.desdeNombre(rs.getString("rol")), rs.getBoolean("activo"));
    }

    /** Alta de usuario: la clave se guarda con sal y hash. */
    public void insertar(Usuario u, String clave) throws NegocioException {
        u.validar();
        Seguridad.validarClave(clave);
        String sal = Seguridad.generarSal();
        Db.exec("INSERT INTO Usuarios(usuario,nombre,sal,clave_hash,rol) VALUES(?,?,?,?,?)",
                u.getUsuario(), u.getNombre(), sal, Seguridad.hash(sal, clave), u.getRol().getNombre());
    }

    @Override public void insertar(Usuario u) throws NegocioException {
        throw new NegocioException("Use el alta con contraseña");
    }

    @Override public void actualizar(Usuario u) throws NegocioException {
        u.validar();
        Db.exec("UPDATE Usuarios SET nombre=?,rol=?,activo=? WHERE id=?",
                u.getNombre(), u.getRol().getNombre(), u.isActivo(), u.getIdUsuario());
    }

    public void cambiarClave(int idUsuario, String clave) throws NegocioException {
        Seguridad.validarClave(clave);
        String sal = Seguridad.generarSal();
        Db.exec("UPDATE Usuarios SET sal=?,clave_hash=? WHERE id=?", sal, Seguridad.hash(sal, clave), idUsuario);
    }

    /** Para iniciar sesión: devuelve el usuario si existe, está activo y la clave coincide. */
    public Optional<Usuario> autenticar(String usuario, String clave) throws NegocioException {
        var filas = Db.query("SELECT id,usuario,nombre,rol,activo,sal,clave_hash FROM Usuarios WHERE usuario=?",
                rs -> new Object[]{new Usuario(rs.getInt(1), rs.getString(2), rs.getString(3), Rol.desdeNombre(rs.getString(4)), rs.getBoolean(5)),
                        rs.getString(6), rs.getString(7)}, usuario);
        if (filas.isEmpty()) return Optional.empty();
        Usuario u = (Usuario) filas.get(0)[0];
        boolean ok = Seguridad.hash((String) filas.get(0)[1], clave).equals(filas.get(0)[2]);
        return ok && u.isActivo() ? Optional.of(u) : Optional.empty();
    }

    public int administradoresActivos() throws NegocioException {
        return Db.query("SELECT COUNT(*) FROM Usuarios WHERE rol=N'Administrador' AND activo=1", rs -> rs.getInt(1)).get(0);
    }
}
