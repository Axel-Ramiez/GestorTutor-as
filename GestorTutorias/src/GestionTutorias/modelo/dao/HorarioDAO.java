package GestionTutorias.modelo.dao;

import GestionTutorias.modelo.ConexionBD;
import GestionTutorias.modelo.pojo.Horario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HorarioDAO {

    public static List<Horario> obtenerHorariosPorTutor(int idTutor) throws SQLException {
        List<Horario> horarios = new ArrayList<>();
        Connection conn = ConexionBD.abrirConexion();
        
        if (conn != null) {
            String sql = "SELECT * FROM horariosdisponibles WHERE id_tutor = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idTutor);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Horario h = new Horario();
                h.setIdHorario(rs.getInt("id_horario"));
                h.setIdTutor(rs.getInt("id_tutor"));
                h.setDiaSemana(rs.getString("dia_semana"));
                h.setHoraInicio(rs.getTime("hora_inicio"));
                h.setHoraFin(rs.getTime("hora_fin"));
                horarios.add(h);
            }
            ConexionBD.cerrarConexion();
        }
        return horarios;
    }

    public static int registrarHorario(Horario horario) throws SQLException {
        int filasAfectadas = 0;
        Connection conn = ConexionBD.abrirConexion();
        
        if (conn != null) {
            String sql = "INSERT INTO horariosdisponibles (id_tutor, dia_semana, hora_inicio, hora_fin) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, horario.getIdTutor());
            stmt.setString(2, horario.getDiaSemana());
            stmt.setTime(3, horario.getHoraInicio());
            stmt.setTime(4, horario.getHoraFin());
            
            filasAfectadas = stmt.executeUpdate();
            ConexionBD.cerrarConexion();
        }
        return filasAfectadas;
    }
    
    public static int eliminarHorario(int idHorario) throws SQLException {
        int filasAfectadas = 0;
        Connection conn = ConexionBD.abrirConexion();
        if (conn != null) {
            String sql = "DELETE FROM horariosdisponibles WHERE id_horario = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idHorario);
            filasAfectadas = stmt.executeUpdate();
            ConexionBD.cerrarConexion();
        }
        return filasAfectadas;
    }
}