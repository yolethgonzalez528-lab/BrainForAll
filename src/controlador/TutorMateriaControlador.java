package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modelo.TutorMateria;

public class TutorMateriaControlador {

    private Connection conectar() {

        Connection conexion = null;

        try {
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/BrainForAll",
                    "root",
                    "");

        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }

        return conexion;
    }

    public boolean guardarTutorMateria(TutorMateria tutorMateria) {

        String sql = "INSERT INTO tutormateria (id_tutor, id_materia) VALUES (?, ?)";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, tutorMateria.getId_tutor());
            ps.setInt(2, tutorMateria.getId_materia());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al guardar asignación: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<TutorMateria> consultarTutorMaterias() {

        ArrayList<TutorMateria> lista = new ArrayList<>();

        String sql = "SELECT * FROM tutormateria";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                TutorMateria tm = new TutorMateria();

                tm.setId_tutor_materia(rs.getInt("id_tutor_materia"));
                tm.setId_tutor(rs.getInt("id_tutor"));
                tm.setId_materia(rs.getInt("id_materia"));

                lista.add(tm);
            }

        } catch (Exception e) {
            System.out.println("Error al consultar asignaciones: " + e.getMessage());
        }

        return lista;
    }

    public boolean actualizarTutorMateria(TutorMateria tutorMateria) {

        String sql = "UPDATE tutormateria SET id_tutor = ?, id_materia = ? "
                   + "WHERE id_tutor_materia = ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, tutorMateria.getId_tutor());
            ps.setInt(2, tutorMateria.getId_materia());
            ps.setInt(3, tutorMateria.getId_tutor_materia());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al actualizar asignación: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarTutorMateria(int id_tutor_materia) {

        String sql = "DELETE FROM tutormateria WHERE id_tutor_materia = ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id_tutor_materia);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar asignación: " + e.getMessage());
            return false;
        }
    }

    public boolean existeAsignacion(int id_tutor, int id_materia) {

        String sql = "SELECT COUNT(*) FROM tutormateria "
                   + "WHERE id_tutor = ? AND id_materia = ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id_tutor);
            ps.setInt(2, id_materia);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            System.out.println("Error al verificar asignación: " + e.getMessage());
        }

        return false;
    }

    public boolean existeOtraAsignacion(int id_tutor, int id_materia,
            int id_tutor_materia) {

        String sql = "SELECT COUNT(*) FROM tutormateria "
                   + "WHERE id_tutor = ? AND id_materia = ? "
                   + "AND id_tutor_materia <> ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id_tutor);
            ps.setInt(2, id_materia);
            ps.setInt(3, id_tutor_materia);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            System.out.println("Error al verificar asignación: " + e.getMessage());
        }

        return false;
    }
    public ArrayList<modelo.Materia> consultarMateriasPorUsuario(int id_usuario) {

        ArrayList<modelo.Materia> lista = new ArrayList<>();

        String sql = "SELECT m.id_materia, m.nombre "
                   + "FROM tutor t "
                   + "INNER JOIN tutormateria tm ON t.id_tutor = tm.id_tutor "
                   + "INNER JOIN materia m ON tm.id_materia = m.id_materia "
                   + "WHERE t.id_usuario = ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id_usuario);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    modelo.Materia materia = new modelo.Materia();

                    materia.setId_materia(rs.getInt("id_materia"));
                    materia.setNombre(rs.getString("nombre"));

                    lista.add(materia);
                }
            }

        } catch (Exception e) {
            System.out.println("Error al consultar materias del tutor: "
                    + e.getMessage());
        }

        return lista;
    }
    
 // CONSULTAR TUTORES Y SUS MATERIAS DISPONIBLES
    public ArrayList<String> consultarTutoresConMaterias() {

        ArrayList<String> lista = new ArrayList<>();

        String sql = "SELECT tm.id_tutor_materia, "
                   + "t.nombre, t.apellido_paterno, t.apellido_materno, "
                   + "m.nombre AS materia "
                   + "FROM tutormateria tm "
                   + "INNER JOIN tutor t ON tm.id_tutor = t.id_tutor "
                   + "INNER JOIN materia m ON tm.id_materia = m.id_materia "
                   + "ORDER BY t.nombre, m.nombre";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String tutor = rs.getString("nombre") + " "
                             + rs.getString("apellido_paterno") + " "
                             + rs.getString("apellido_materno");

                String materia = rs.getString("materia");

                int idTutorMateria = rs.getInt("id_tutor_materia");

                lista.add(
                    idTutorMateria + " | " + tutor + " | " + materia
                );
            }

        } catch (Exception e) {
            System.out.println(
                "Error al consultar tutores disponibles: " + e.getMessage()
            );
        }

        return lista;
    }
}