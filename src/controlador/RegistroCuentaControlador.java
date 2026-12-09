package controlador;

import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import modelo.PasswordUtil;

public class RegistroCuentaControlador {

    private static final String URL = "jdbc:mysql://localhost:3306/BrainForAll";
    private static final String USUARIO_BD = "root";
    private static final String PASSWORD_BD = "";

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO_BD, PASSWORD_BD);
    }

    public String registrarCuenta(
            String tipoCuenta,
            String username,
            String email,
            String password,
            String nombre,
            String apellidoPaterno,
            String apellidoMaterno,
            String grupo,
            String semestre,
            String especialidad,
            String telefono) {

        int idRol;

        switch (tipoCuenta.toUpperCase()) {
            case "ALUMNO":
                idRol = 1;
                break;

            case "RESPONSABLE":
                idRol = 2;
                break;

            case "TUTOR":
                idRol = 3;
                break;

            default:
                return "Tipo de cuenta no válido.";
        }

        if (username == null || username.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {
            return "Completa los datos de usuario.";
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre es obligatorio.";
        }

        Connection conexion = null;

        try {
            String hash = PasswordUtil.generarHash(password);
            byte[] passwordBytes = hash.getBytes(StandardCharsets.UTF_8);

            conexion = conectar();
            conexion.setAutoCommit(false);

            String sqlUsuario = "INSERT INTO usuario "
                    + "(username, email, password, fecha_registro, id_rol) "
                    + "VALUES (?, ?, ?, CURRENT_TIMESTAMP, ?)";

            int idUsuario;

            try (PreparedStatement ps = conexion.prepareStatement(
                    sqlUsuario, PreparedStatement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, username.trim());
                ps.setString(2, email.trim());
                ps.setBytes(3, passwordBytes);
                ps.setInt(4, idRol);

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException("No se pudo obtener el ID del usuario.");
                    }

                    idUsuario = rs.getInt(1);
                }
            }

            if (idRol == 1) {

                if (apellidoPaterno == null || apellidoPaterno.trim().isEmpty()
                        || apellidoMaterno == null || apellidoMaterno.trim().isEmpty()
                        || grupo == null || grupo.trim().isEmpty()
                        || semestre == null || semestre.trim().isEmpty()) {
                    throw new SQLException("Completa los datos del alumno.");
                }

                String sqlAlumno = "INSERT INTO alumno "
                        + "(id_usuario, nombre, apellido_paterno, apellido_materno, grupo, semestre) "
                        + "VALUES (?, ?, ?, ?, ?, ?)";

                try (PreparedStatement ps = conexion.prepareStatement(sqlAlumno)) {
                    ps.setInt(1, idUsuario);
                    ps.setString(2, nombre.trim());
                    ps.setString(3, apellidoPaterno.trim());
                    ps.setString(4, apellidoMaterno.trim());
                    ps.setString(5, grupo.trim());
                    ps.setString(6, semestre.trim());

                    ps.executeUpdate();
                }

            } else if (idRol == 2) {

                String sqlResponsable = "INSERT INTO responsable_cuenta "
                        + "(id_usuario, nombre, apellido_paterno, apellido_materno, telefono, correo) "
                        + "VALUES (?, ?, ?, ?, ?, ?)";

                try (PreparedStatement ps = conexion.prepareStatement(sqlResponsable)) {
                    ps.setInt(1, idUsuario);
                    ps.setString(2, nombre.trim());
                    ps.setString(3, apellidoPaterno);
                    ps.setString(4, apellidoMaterno);
                    ps.setString(5, telefono);
                    ps.setString(6, email.trim());

                    ps.executeUpdate();
                }

            } else if (idRol == 3) {

                if (apellidoPaterno == null || apellidoPaterno.trim().isEmpty()
                        || apellidoMaterno == null || apellidoMaterno.trim().isEmpty()
                        || especialidad == null || especialidad.trim().isEmpty()) {
                    throw new SQLException("Completa los datos del tutor.");
                }

                String sqlTutor = "INSERT INTO tutor "
                        + "(id_usuario, nombre, apellido_paterno, apellido_materno, "
                        + "especialidad, correo, contraseña, estado_aprobacion) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, 'Pendiente')";

                try (PreparedStatement ps = conexion.prepareStatement(sqlTutor)) {
                    ps.setInt(1, idUsuario);
                    ps.setString(2, nombre.trim());
                    ps.setString(3, apellidoPaterno.trim());
                    ps.setString(4, apellidoMaterno.trim());
                    ps.setString(5, especialidad.trim());
                    ps.setString(6, email.trim());
                    ps.setBytes(7, passwordBytes);

                    ps.executeUpdate();
                }
            }

            conexion.commit();

            return "Cuenta registrada correctamente.";

        } catch (Exception e) {

            if (conexion != null) {
                try {
                    conexion.rollback();
                } catch (SQLException ex) {
                    e.addSuppressed(ex);
                }
            }

            if (e instanceof SQLException
                    && ((SQLException) e).getErrorCode() == 1062) {
                return "El nombre de usuario o correo ya está registrado.";
            }

            return "No se pudo registrar la cuenta: " + e.getMessage();

        } finally {

            if (conexion != null) {
                try {
                    conexion.setAutoCommit(true);
                    conexion.close();
                } catch (SQLException e) {
                    System.out.println("Error al cerrar la conexión: " + e.getMessage());
                }
            }
        }
    }
}