package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import modelo.Material;

public class MaterialControlador {

    private Connection conectar() throws SQLException {

        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/BrainForAll",
            "root",
            ""
        );
    }

    // CONSULTAR MATERIALES DE UNA MATERIA
    public ArrayList<Material> consultarMaterialesPorMateria(int id_materia) {

        ArrayList<Material> lista = new ArrayList<>();

        String sql = "SELECT * FROM material "
                   + "WHERE id_materia = ? "
                   + "ORDER BY fecha_publicacion DESC";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_materia);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Material material = new Material();

                    material.setId_material(rs.getInt("id_material"));
                    material.setId_materia(rs.getInt("id_materia"));
                    material.setId_tutor(rs.getInt("id_tutor"));
                    material.setTitulo(rs.getString("titulo"));
                    material.setTipo_material(rs.getString("tipo_material"));
                    material.setDescripcion(rs.getString("descripcion"));
                    material.setUrl_archivo(rs.getString("url_archivo"));

                    if (rs.getTimestamp("fecha_publicacion") != null) {
                        material.setFecha_publicacion(
                            rs.getTimestamp("fecha_publicacion").toLocalDateTime()
                        );
                    }

                    lista.add(material);
                }
            }

        } catch (SQLException e) {

            System.out.println("Error al consultar materiales.");
            e.printStackTrace();
        }

        return lista;
    }
 // PUBLICAR MATERIAL DE ESTUDIO
    public boolean publicarMaterial(Material material, int id_usuario) {

        String sql = "INSERT INTO material "
                   + "(id_materia, id_tutor, titulo, tipo_material, "
                   + "descripcion, url_archivo, fecha_publicacion) "
                   + "SELECT ?, t.id_tutor, ?, ?, ?, ?, NOW() "
                   + "FROM tutor t "
                   + "WHERE t.id_usuario = ? "
                   + "AND EXISTS ("
                   + "SELECT 1 FROM tutormateria tm "
                   + "WHERE tm.id_tutor = t.id_tutor "
                   + "AND tm.id_materia = ?"
                   + ")";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, material.getId_materia());
            ps.setString(2, material.getTitulo());
            ps.setString(3, material.getTipo_material());
            ps.setString(4, material.getDescripcion());
            ps.setString(5, material.getUrl_archivo());
            ps.setInt(6, id_usuario);
            ps.setInt(7, material.getId_materia());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al publicar material.");
            e.printStackTrace();
            return false;
        }
    }
}