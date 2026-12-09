package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import modelo.Materia;

public class AlumnoMateriaControlador {

    private Connection conectar() throws SQLException {

        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/BrainForAll",
            "root",
            ""
        );
    }

    // ASIGNAR MATERIA A UN ALUMNO
    public boolean asignarMateria(int id_alumno, int id_materia) {

        String sql = "INSERT INTO alumno_materia (id_alumno, id_materia) "
                   + "VALUES (?, ?)";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_alumno);
            ps.setInt(2, id_materia);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error al asignar materia.");
            e.printStackTrace();
            return false;
        }
    }

    // CONSULTAR SI YA EXISTE UNA ASIGNACIÓN
    public boolean existeAsignacion(int id_alumno, int id_materia) {

        String sql = "SELECT COUNT(*) FROM alumno_materia "
                   + "WHERE id_alumno = ? AND id_materia = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_alumno);
            ps.setInt(2, id_materia);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {

            System.out.println("Error al verificar asignación.");
            e.printStackTrace();
        }

        return false;
    }

    // CONSULTAR MATERIAS DEL ALUMNO
    public ArrayList<Materia> consultarMateriasAlumno(int id_usuario) {

        ArrayList<Materia> lista = new ArrayList<>();

        String sql = "SELECT m.id_materia, m.nombre "
                   + "FROM alumno a "
                   + "INNER JOIN alumno_materia am "
                   + "ON a.id_alumno = am.id_alumno "
                   + "INNER JOIN materia m "
                   + "ON am.id_materia = m.id_materia "
                   + "WHERE a.id_usuario = ? "
                   + "ORDER BY m.nombre";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_usuario);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Materia materia = new Materia();

                    materia.setId_materia(rs.getInt("id_materia"));
                    materia.setNombre(rs.getString("nombre"));

                    lista.add(materia);
                }
            }

        } catch (SQLException e) {

            System.out.println("Error al consultar materias del alumno.");
            e.printStackTrace();
        }

        return lista;
    }
}