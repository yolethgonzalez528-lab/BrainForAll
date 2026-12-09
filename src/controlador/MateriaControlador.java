package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modelo.Materia;

public class MateriaControlador {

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

    public boolean guardarMateria(Materia materia) {

        String sql = "INSERT INTO materia (nombre) VALUES (?)";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, materia.getNombre());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al guardar materia: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Materia> consultarMaterias() {

        ArrayList<Materia> lista = new ArrayList<>();

        String sql = "SELECT * FROM materia";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Materia materia = new Materia();

                materia.setId_materia(rs.getInt("id_materia"));
                materia.setNombre(rs.getString("nombre"));

                lista.add(materia);
            }

        } catch (Exception e) {
            System.out.println("Error al consultar materias: " + e.getMessage());
        }

        return lista;
    }

    public boolean actualizarMateria(Materia materia) {

        String sql = "UPDATE materia SET nombre = ? WHERE id_materia = ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, materia.getNombre());
            ps.setInt(2, materia.getId_materia());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al actualizar materia: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarMateria(int id_materia) {

        String sql = "DELETE FROM materia WHERE id_materia = ?";

        try (Connection conexion = conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id_materia);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar materia: " + e.getMessage());
            return false;
        }
    }
}