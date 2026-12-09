package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.nio.charset.StandardCharsets;

import modelo.Tutor;
import modelo.PasswordUtil;

public class TutorControlador {

    private Connection conectar() throws SQLException {

        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/BrainForAll",
            "root",
            ""
        );
    }

    // REGISTRAR TUTOR
    public boolean guardarTutor(Tutor tutor) {

        String sql = "INSERT INTO tutor "
                + "(id_usuario, nombre, apellido_paterno, apellido_materno, "
                + "especialidad, correo, `contraseña`) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String hash = PasswordUtil.generarHash(tutor.getContraseña());

            ps.setInt(1, tutor.getId_usuario());
            ps.setString(2, tutor.getNombre());
            ps.setString(3, tutor.getApellido_paterno());
            ps.setString(4, tutor.getApellido_materno());
            ps.setString(5, tutor.getEspecialidad());
            ps.setString(6, tutor.getCorreo());
            ps.setBytes(7, hash.getBytes(StandardCharsets.UTF_8));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    // CONSULTAR TUTORES
    public ArrayList<Tutor> consultarTutores() {

        ArrayList<Tutor> lista = new ArrayList<>();

        String sql = "SELECT id_tutor, id_usuario, nombre, "
                + "apellido_paterno, apellido_materno, "
                + "especialidad, correo FROM tutor";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Tutor tutor = new Tutor();

                tutor.setId_tutor(rs.getInt("id_tutor"));
                tutor.setId_usuario(rs.getInt("id_usuario"));
                tutor.setNombre(rs.getString("nombre"));
                tutor.setApellido_paterno(rs.getString("apellido_paterno"));
                tutor.setApellido_materno(rs.getString("apellido_materno"));
                tutor.setEspecialidad(rs.getString("especialidad"));
                tutor.setCorreo(rs.getString("correo"));

                lista.add(tutor);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR TUTOR
    public boolean actualizarTutor(Tutor tutor) {

        String sql;

        boolean cambiarPassword =
                tutor.getContraseña() != null
                && !tutor.getContraseña().trim().isEmpty();

        if (cambiarPassword) {

            sql = "UPDATE tutor SET id_usuario = ?, nombre = ?, "
                    + "apellido_paterno = ?, apellido_materno = ?, "
                    + "especialidad = ?, correo = ?, `contraseña` = ? "
                    + "WHERE id_tutor = ?";

        } else {

            sql = "UPDATE tutor SET id_usuario = ?, nombre = ?, "
                    + "apellido_paterno = ?, apellido_materno = ?, "
                    + "especialidad = ?, correo = ? "
                    + "WHERE id_tutor = ?";
        }

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, tutor.getId_usuario());
            ps.setString(2, tutor.getNombre());
            ps.setString(3, tutor.getApellido_paterno());
            ps.setString(4, tutor.getApellido_materno());
            ps.setString(5, tutor.getEspecialidad());
            ps.setString(6, tutor.getCorreo());

            if (cambiarPassword) {

                String hash = PasswordUtil.generarHash(
                    tutor.getContraseña()
                );

                ps.setBytes(7, hash.getBytes(StandardCharsets.UTF_8));
                ps.setInt(8, tutor.getId_tutor());

            } else {

                ps.setInt(7, tutor.getId_tutor());
            }

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR TUTOR
    public boolean eliminarTutor(int id_tutor) {

        String sql = "DELETE FROM tutor WHERE id_tutor = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_tutor);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    // COMPROBAR SI EXISTE UN TUTOR
    public boolean existeTutor(String correo, int id_usuario) {

        String sql = "SELECT COUNT(*) FROM tutor "
                + "WHERE correo = ? OR id_usuario = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, correo);
            ps.setInt(2, id_usuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

    // COMPROBAR DUPLICADOS AL ACTUALIZAR
    public boolean existeOtroTutor(
            String correo, int id_usuario, int id_tutor) {

        String sql = "SELECT COUNT(*) FROM tutor "
                + "WHERE (correo = ? OR id_usuario = ?) "
                + "AND id_tutor <> ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, correo);
            ps.setInt(2, id_usuario);
            ps.setInt(3, id_tutor);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }
}