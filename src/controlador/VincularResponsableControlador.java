package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import modelo.Sesion;

public class VincularResponsableControlador {

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/BrainForAll",
            "root",
            ""
        );
    }

    // CONSULTAR CUENTAS DE RESPONSABLES
    public ArrayList<String[]> consultarResponsables() {

        ArrayList<String[]> lista = new ArrayList<>();

        String sql = "SELECT id_responsable_cuenta, nombre, "
                   + "apellido_paterno, apellido_materno, correo "
                   + "FROM responsable_cuenta "
                   + "ORDER BY nombre";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String[] responsable = {
                    rs.getString("id_responsable_cuenta"),
                    rs.getString("nombre"),
                    rs.getString("apellido_paterno"),
                    rs.getString("apellido_materno"),
                    rs.getString("correo")
                };

                lista.add(responsable);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar responsables: "
                    + e.getMessage());
        }

        return lista;
    }

    // CONSULTAR ALUMNOS
    public ArrayList<String[]> consultarAlumnos() {

        ArrayList<String[]> lista = new ArrayList<>();

        String sql = "SELECT id_alumno, nombre, apellido_paterno, "
                   + "apellido_materno, grupo, semestre "
                   + "FROM alumno ORDER BY nombre";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String[] alumno = {
                    rs.getString("id_alumno"),
                    rs.getString("nombre"),
                    rs.getString("apellido_paterno"),
                    rs.getString("apellido_materno"),
                    rs.getString("grupo"),
                    rs.getString("semestre")
                };

                lista.add(alumno);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar alumnos: "
                    + e.getMessage());
        }

        return lista;
    }

    // VINCULAR RESPONSABLE CON ALUMNO
    public boolean vincularResponsable(
            int idResponsable,
            int idAlumno,
            String parentesco) {

        if (!Sesion.esAdmin()) {
            System.out.println("Acceso denegado.");
            return false;
        }

        String sql = "INSERT INTO responsable_alumno "
                   + "(id_responsable_cuenta, id_alumno, parentesco) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idResponsable);
            ps.setInt(2, idAlumno);
            ps.setString(3, parentesco);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println("Esta vinculación ya existe.");
            } else {
                System.out.println("Error al vincular: "
                        + e.getMessage());
            }

            return false;
        }
    }
}