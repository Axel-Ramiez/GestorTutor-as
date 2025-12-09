package GestionTutorias.dominio;

import GestionTutorias.modelo.ConexionBD;
import GestionTutorias.modelo.pojo.Usuario;
import GestionTutorias.modelo.dao.AutenticacionDAO;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;

public class AutenticacionImp {
    public static HashMap<String, Object> validarLogin(String matricula, String password) {
        HashMap<String, Object> respuesta = new HashMap<>();
        Connection conexion = ConexionBD.abrirConexion();
        
        try {
            Usuario usuario = AutenticacionDAO.verificarUsuarioSesion(matricula, password, conexion);
            
            if (usuario != null) {
                respuesta.put("error", false);
                respuesta.put("mensaje", "Bienvenido al sistema");
                respuesta.put("usuario", usuario);
            } else {
                respuesta.put("error", true);
                respuesta.put("mensaje", "Credenciales incorrectas, verifique matrícula y contraseña.");
            }
        } catch (SQLException ex) {
            respuesta.put("error", true);
            respuesta.put("mensaje", "Error de conexión: " + ex.getMessage());
        } finally {
            ConexionBD.cerrarConexion();
        }
        
        return respuesta;
    }
}
