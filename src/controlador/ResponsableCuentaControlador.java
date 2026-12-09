package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ResponsableCuentaControlador {

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/BrainForAll",
            "root",
            ""
        );
    }

    // CONSULTAR LOS DATOS DEL RESPONSABLE
    public String consultarNombreResponsable(int idUsuario) {

        String nombre = null;

        String sql = "SELECT nombre FROM responsable_cuenta "
                   + "WHERE id_usuario = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    nombre = rs.getString("nombre");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar responsable: "
                    + e.getMessage());
        }

        return nombre;
    }

    // CONSULTAR LOS ALUMNOS VINCULADOS AL RESPONSABLE
    public ArrayList<String[]> consultarAlumnosVinculados(int idUsuario) {

        ArrayList<String[]> lista = new ArrayList<>();

        String sql = "SELECT a.id_alumno, a.nombre, "
                   + "a.apellido_paterno, a.apellido_materno, "
                   + "a.grupo, a.semestre, ra.parentesco "
                   + "FROM responsable_cuenta rc "
                   + "INNER JOIN responsable_alumno ra "
                   + "ON rc.id_responsable_cuenta = ra.id_responsable_cuenta "
                   + "INNER JOIN alumno a "
                   + "ON ra.id_alumno = a.id_alumno "
                   + "WHERE rc.id_usuario = ? "
                   + "ORDER BY a.nombre";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String[] alumno = {
                        rs.getString("id_alumno"),
                        rs.getString("nombre"),
                        rs.getString("apellido_paterno"),
                        rs.getString("apellido_materno"),
                        rs.getString("grupo"),
                        rs.getString("semestre"),
                        rs.getString("parentesco")
                    };

                    lista.add(alumno);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar alumnos vinculados: "
                    + e.getMessage());
        }

        return lista;
    }
}