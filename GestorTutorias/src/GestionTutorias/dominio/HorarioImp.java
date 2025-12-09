package GestionTutorias.dominio;

import GestionTutorias.modelo.dao.HorarioDAO;
import GestionTutorias.modelo.pojo.Horario;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

public class HorarioImp{
    
    public static HashMap<String, Object> obtenerHorarios(int idTutor){
        HashMap<String, Object> respuesta = new HashMap<>();
        try {
            List<Horario> lista = HorarioDAO.obtenerHorariosPorTutor(idTutor);
            respuesta.put("error", false);
            respuesta.put("horarios", lista);
        } catch (SQLException e) {
            respuesta.put("error", true);
            respuesta.put("mensaje", e.getMessage());
        }
        return respuesta;
    }
    
    public static HashMap<String, Object> registrar(Horario horario){
        HashMap<String, Object> respuesta = new HashMap<>();
        try {
            int resultado = HorarioDAO.registrarHorario(horario);
            if(resultado > 0){
                respuesta.put("error", false);
                respuesta.put("mensaje", "Horario registrado correctamente");
            } else {
                respuesta.put("error", true);
                respuesta.put("mensaje", "No se pudo registrar el horario");
            }
        } catch (SQLException e) {
            respuesta.put("error", true);
            respuesta.put("mensaje", e.getMessage());
        }
        return respuesta;
    }
    
    public static HashMap<String, Object> eliminar(int idHorario){
        HashMap<String, Object> respuesta = new HashMap<>();
        try {
            int resultado = HorarioDAO.eliminarHorario(idHorario);
            if(resultado > 0){
                respuesta.put("error", false);
                respuesta.put("mensaje", "Horario eliminado correctamente");
            } else {
                respuesta.put("error", true);
                respuesta.put("mensaje", "No se pudo eliminar");
            }
        } catch (SQLException e) {
            respuesta.put("error", true);
            respuesta.put("mensaje", e.getMessage());
        }
        return respuesta;
    }
}