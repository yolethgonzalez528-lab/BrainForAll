package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import modelo.Responsable;

public class ResponsableControlador {

    private Connection conectar() {

        Connection conexion = null;

        try {
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/BrainForAll",
                    "root",
                    "");

        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }

        return conexion;
    }

    public boolean guardarResponsable(Responsable responsable) {

        String sql = "INSERT INTO responsable "
                + "(id_alumno, nombre, parentesco, telefono, correo) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, responsable.getId_alumno());
            ps.setString(2, responsable.getNombre());
            ps.setString(3, responsable.getParentesco());
            ps.setString(4, responsable.getTelefono());
            ps.setString(5, responsable.getCorreo());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al guardar responsable: "
                    + e.getMessage());
            return false;
        }
    }

    public ArrayList<Responsable> consultarResponsables() {

        ArrayList<Responsable> lista = new ArrayList<>();

        String sql = "SELECT * FROM responsable";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Responsable responsable = new Responsable(
                        rs.getInt("id_responsable"),
                        rs.getInt("id_alumno"),
                        rs.getString("nombre"),
                        rs.getString("parentesco"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                );

                lista.add(responsable);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar responsables: "
                    + e.getMessage());
        }

        return lista;
    }

    public boolean actualizarResponsable(Responsable responsable) {

        String sql = "UPDATE responsable SET "
                + "id_alumno = ?, nombre = ?, parentesco = ?, "
                + "telefono = ?, correo = ? "
                + "WHERE id_responsable = ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, responsable.getId_alumno());
            ps.setString(2, responsable.getNombre());
            ps.setString(3, responsable.getParentesco());
            ps.setString(4, responsable.getTelefono());
            ps.setString(5, responsable.getCorreo());
            ps.setInt(6, responsable.getId_responsable());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar responsable: "
                    + e.getMessage());
            return false;
        }
    }

    public boolean eliminarResponsable(int id_responsable) {

        String sql = "DELETE FROM responsable "
                + "WHERE id_responsable = ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id_responsable);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar responsable: "
                    + e.getMessage());
            return false;
        }
    }

    public boolean existeResponsable(int id_alumno) {

        String sql = "SELECT COUNT(*) FROM responsable "
                + "WHERE id_alumno = ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id_alumno);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al verificar responsable: "
                    + e.getMessage());
        }

        return false;
    }
}