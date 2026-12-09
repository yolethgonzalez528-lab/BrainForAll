package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;

import modelo.Alumno;

public class AlumnoControlador {

    private Connection conectar() throws SQLException {

        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/BrainForAll",
            "root",
            ""
        );
    }

    // REGISTRAR ALUMNO
    public boolean guardarAlumno(Alumno alumno) {

        String sql = "INSERT INTO alumno "
                + "(id_usuario, nombre, apellido_paterno, "
                + "apellido_materno, grupo, semestre) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, alumno.getId_usuario());
            ps.setString(2, alumno.getNombre());
            ps.setString(3, alumno.getApellido_paterno());
            ps.setString(4, alumno.getApellido_materno());
            ps.setString(5, alumno.getGrupo());
            ps.setInt(6, alumno.getSemestre());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error al registrar alumno.");
            e.printStackTrace();
            return false;
        }
    }

    // CONSULTAR ALUMNOS
    public ArrayList<Alumno> consultarAlumnos() {

        ArrayList<Alumno> lista = new ArrayList<>();

        String sql = "SELECT * FROM alumno";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Alumno alumno = new Alumno();

                alumno.setId_alumno(rs.getInt("id_alumno"));
                alumno.setId_usuario(rs.getInt("id_usuario"));
                alumno.setNombre(rs.getString("nombre"));
                alumno.setApellido_paterno(
                    rs.getString("apellido_paterno")
                );
                alumno.setApellido_materno(
                    rs.getString("apellido_materno")
                );
                alumno.setGrupo(rs.getString("grupo"));
                alumno.setSemestre(rs.getInt("semestre"));

                lista.add(alumno);
            }

        } catch (SQLException e) {

            System.out.println("Error al consultar alumnos.");
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR ALUMNO
    public boolean actualizarAlumno(Alumno alumno) {

        String sql = "UPDATE alumno SET "
                + "id_usuario = ?, nombre = ?, "
                + "apellido_paterno = ?, apellido_materno = ?, "
                + "grupo = ?, semestre = ? "
                + "WHERE id_alumno = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, alumno.getId_usuario());
            ps.setString(2, alumno.getNombre());
            ps.setString(3, alumno.getApellido_paterno());
            ps.setString(4, alumno.getApellido_materno());
            ps.setString(5, alumno.getGrupo());
            ps.setInt(6, alumno.getSemestre());
            ps.setInt(7, alumno.getId_alumno());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error al actualizar alumno.");
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR ALUMNO
    public boolean eliminarAlumno(int id_alumno) {

        String sql = "DELETE FROM alumno WHERE id_alumno = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_alumno);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Error al eliminar alumno.");
            e.printStackTrace();
            return false;
        }
    }
}