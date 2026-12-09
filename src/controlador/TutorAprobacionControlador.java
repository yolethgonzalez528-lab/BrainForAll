package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TutorAprobacionControlador {

    private static final String URL = "jdbc:mysql://localhost:3306/BrainForAll";
    private static final String USUARIO_BD = "root";
    private static final String PASSWORD_BD = "";

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO_BD, PASSWORD_BD);
    }

    // CONSULTAR ESTADO DE APROBACIÓN
    public String consultarEstado(int idUsuario) {

        String sql = "SELECT estado_aprobacion FROM tutor WHERE id_usuario = ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("estado_aprobacion");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar aprobación: " + e.getMessage());
        }

        return null;
    }

    // CONSULTAR TUTORES PENDIENTES
    public ArrayList<String[]> consultarTutoresPendientes() {

        ArrayList<String[]> lista = new ArrayList<>();

        String sql = "SELECT t.id_tutor, t.id_usuario, t.nombre, "
                + "t.apellido_paterno, t.apellido_materno, "
                + "t.especialidad, t.correo "
                + "FROM tutor t "
                + "WHERE t.estado_aprobacion = 'Pendiente' "
                + "ORDER BY t.id_tutor";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String[] tutor = {
                    String.valueOf(rs.getInt("id_tutor")),
                    String.valueOf(rs.getInt("id_usuario")),
                    rs.getString("nombre"),
                    rs.getString("apellido_paterno"),
                    rs.getString("apellido_materno"),
                    rs.getString("especialidad"),
                    rs.getString("correo")
                };

                lista.add(tutor);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar tutores: " + e.getMessage());
        }

        return lista;
    }

    // APROBAR TUTOR
    public boolean aprobarTutor(int idTutor) {

        String sql = "UPDATE tutor "
                + "SET estado_aprobacion = 'Aprobado' "
                + "WHERE id_tutor = ? AND estado_aprobacion = 'Pendiente'";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idTutor);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.out.println("Error al aprobar tutor: " + e.getMessage());
            return false;
        }
    }

    // RECHAZAR TUTOR
    public boolean rechazarTutor(int idTutor) {

        String sql = "UPDATE tutor "
                + "SET estado_aprobacion = 'Rechazado' "
                + "WHERE id_tutor = ? AND estado_aprobacion = 'Pendiente'";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idTutor);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.out.println("Error al rechazar tutor: " + e.getMessage());
            return false;
        }
    }
}