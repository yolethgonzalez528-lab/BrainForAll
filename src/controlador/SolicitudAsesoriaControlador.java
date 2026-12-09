package controlador;

import modelo.SolicitudAsesoria;
import java.sql.*;
import java.util.ArrayList;

public class SolicitudAsesoriaControlador {

    public Connection conectar() {
        Connection conexion = null;

        try {
            conexion = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/BrainForAll",
                "root",
                ""
            );
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }

        return conexion;
    }

    public boolean registrarSolicitud(SolicitudAsesoria solicitud) {
        String sql = "INSERT INTO solicitud_asesoria "
                + "(id_alumno, id_tutor_materia, fecha_solicitud, estado) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, solicitud.getIdAlumno());
            ps.setInt(2, solicitud.getIdTutorMateria());
            ps.setTimestamp(3, new Timestamp(
                    solicitud.getFechaSolicitud().getTime()));
            ps.setString(4, solicitud.getEstado());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al registrar solicitud: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<SolicitudAsesoria> consultarSolicitudes() {
        ArrayList<SolicitudAsesoria> lista = new ArrayList<>();

        String sql = "SELECT * FROM solicitud_asesoria";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                SolicitudAsesoria solicitud = new SolicitudAsesoria();

                solicitud.setIdSolicitud(rs.getInt("id_solicitud"));
                solicitud.setIdAlumno(rs.getInt("id_alumno"));
                solicitud.setIdTutorMateria(rs.getInt("id_tutor_materia"));
                solicitud.setFechaSolicitud(rs.getTimestamp("fecha_solicitud"));
                solicitud.setEstado(rs.getString("estado"));

                lista.add(solicitud);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar solicitudes: " + e.getMessage());
        }

        return lista;
    }

    public boolean actualizarSolicitud(SolicitudAsesoria solicitud) {
        String sql = "UPDATE solicitud_asesoria SET "
                + "id_alumno = ?, id_tutor_materia = ?, "
                + "fecha_solicitud = ?, estado = ? "
                + "WHERE id_solicitud = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, solicitud.getIdAlumno());
            ps.setInt(2, solicitud.getIdTutorMateria());
            ps.setTimestamp(3, new Timestamp(
                    solicitud.getFechaSolicitud().getTime()));
            ps.setString(4, solicitud.getEstado());
            ps.setInt(5, solicitud.getIdSolicitud());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar solicitud: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarSolicitud(int idSolicitud) {
        String sql = "DELETE FROM solicitud_asesoria WHERE id_solicitud = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idSolicitud);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar solicitud: " + e.getMessage());
            return false;
        }
    }

    public SolicitudAsesoria buscarSolicitud(int idSolicitud) {
        String sql = "SELECT * FROM solicitud_asesoria WHERE id_solicitud = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idSolicitud);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    SolicitudAsesoria solicitud = new SolicitudAsesoria();

                    solicitud.setIdSolicitud(rs.getInt("id_solicitud"));
                    solicitud.setIdAlumno(rs.getInt("id_alumno"));
                    solicitud.setIdTutorMateria(rs.getInt("id_tutor_materia"));
                    solicitud.setFechaSolicitud(rs.getTimestamp("fecha_solicitud"));
                    solicitud.setEstado(rs.getString("estado"));

                    return solicitud;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar solicitud: " + e.getMessage());
        }

        return null;
    }
    
 // CONSULTAR SOLICITUDES RECIBIDAS POR EL TUTOR
    public ArrayList<SolicitudAsesoria> consultarSolicitudesTutor(int id_usuario) {

        ArrayList<SolicitudAsesoria> lista = new ArrayList<>();

        String sql = "SELECT s.* "
                   + "FROM solicitud_asesoria s "
                   + "INNER JOIN tutormateria tm "
                   + "ON s.id_tutor_materia = tm.id_tutor_materia "
                   + "INNER JOIN tutor t ON tm.id_tutor = t.id_tutor "
                   + "WHERE t.id_usuario = ? "
                   + "ORDER BY s.fecha_solicitud DESC";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_usuario);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    SolicitudAsesoria solicitud = new SolicitudAsesoria();

                    solicitud.setIdSolicitud(rs.getInt("id_solicitud"));
                    solicitud.setIdAlumno(rs.getInt("id_alumno"));
                    solicitud.setIdTutorMateria(rs.getInt("id_tutor_materia"));
                    solicitud.setFechaSolicitud(
                        rs.getTimestamp("fecha_solicitud")
                    );
                    solicitud.setEstado(rs.getString("estado"));

                    lista.add(solicitud);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al consultar solicitudes del tutor: " + e.getMessage()
            );
        }

        return lista;
    }


    // CONSULTAR SOLICITUDES DEL ALUMNO
    public ArrayList<SolicitudAsesoria> consultarSolicitudesAlumno(int id_usuario) {

        ArrayList<SolicitudAsesoria> lista = new ArrayList<>();

        String sql = "SELECT s.* "
                   + "FROM solicitud_asesoria s "
                   + "INNER JOIN alumno a ON s.id_alumno = a.id_alumno "
                   + "WHERE a.id_usuario = ? "
                   + "ORDER BY s.fecha_solicitud DESC";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_usuario);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    SolicitudAsesoria solicitud = new SolicitudAsesoria();

                    solicitud.setIdSolicitud(rs.getInt("id_solicitud"));
                    solicitud.setIdAlumno(rs.getInt("id_alumno"));
                    solicitud.setIdTutorMateria(rs.getInt("id_tutor_materia"));
                    solicitud.setFechaSolicitud(
                        rs.getTimestamp("fecha_solicitud")
                    );
                    solicitud.setEstado(rs.getString("estado"));

                    lista.add(solicitud);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al consultar solicitudes del alumno: " + e.getMessage()
            );
        }

        return lista;
    }
}