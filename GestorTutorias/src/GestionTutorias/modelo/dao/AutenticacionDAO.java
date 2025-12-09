package GestionTutorias.modelo.dao;

import GestionTutorias.modelo.pojo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AutenticacionDAO {
    public static Usuario verificarUsuarioSesion(String matricula, String password, Connection conexion) throws SQLException {
        Usuario usuarioVerificado = null;
        
        if (conexion != null) {
            String sql = "SELECT u.id_usuario, u.nombre_completo, u.matricula, u.id_rol, r.nombre_rol " +
                         "FROM usuarios u " +
                         "INNER JOIN roles r ON u.id_rol = r.id_rol " +
                         "WHERE BINARY u.matricula = ? AND BINARY u.contrasena = ?";
            
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            sentencia.setString(1, matricula);
            sentencia.setString(2, password);
            ResultSet resultado = sentencia.executeQuery();
            
            if (resultado.next()) {
                usuarioVerificado = new Usuario();
                usuarioVerificado.setIdUsuario(resultado.getInt("id_usuario"));
                usuarioVerificado.setNombreCompleto(resultado.getString("nombre_completo"));
                usuarioVerificado.setMatricula(resultado.getString("matricula"));
                usuarioVerificado.setIdRol(resultado.getInt("id_rol"));
                usuarioVerificado.setNombreRol(resultado.getString("nombre_rol"));
            }
        }
        return usuarioVerificado;
    }
}
