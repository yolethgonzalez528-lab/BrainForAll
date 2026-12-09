package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;

import modelo.Usuario;
import modelo.PasswordUtil;
import modelo.Sesion;

public class UsuarioControlador {

    private static final String URL =
        "jdbc:mysql://localhost:3306/BrainForAll";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Connection con;

    // =====================================================
    // CONEXIÓN
    // =====================================================

    public Connection conectar() {

        try {

            con = DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
            );

            System.out.println(
                "Conexion exitosa con BrainForAll"
            );

        } catch (SQLException e) {

            System.out.println(
                "Error al conectar con MySQL"
            );

            e.printStackTrace();
        }

        return con;
    }

    // =====================================================
    // GUARDAR USUARIO NORMAL
    // No asigna el rol ADMIN.
    // =====================================================

    public boolean guardarUsuario(Usuario usuario) {

        String sql =
            "INSERT INTO usuario "
            + "(username, email, password, fecha_registro) "
            + "VALUES (?, ?, ?, ?)";

        try (Connection conexion =
                DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setString(1, usuario.getUsername());
            consulta.setString(2, usuario.getEmail());

            String hash = PasswordUtil.generarHash(
                usuario.getPassword()
            );

            consulta.setBytes(
                3,
                hash.getBytes(
                    java.nio.charset.StandardCharsets.UTF_8
                )
            );

            Date fecha = usuario.getFecha_registro();

            if (fecha == null) {
                fecha = new Date();
            }

            consulta.setTimestamp(
                4,
                new Timestamp(fecha.getTime())
            );

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                "Error al guardar usuario."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // COMPROBAR SI EXISTE UN ADMINISTRADOR
    // =====================================================

    public boolean existeAdministrador() {

        String sql =
            "SELECT COUNT(*) "
            + "FROM usuario u "
            + "INNER JOIN rol r ON u.id_rol = r.id_rol "
            + "WHERE r.nombre = 'ADMIN'";

        try (Connection conexion =
                DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement consulta =
                conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            if (resultado.next()) {
                return resultado.getInt(1) > 0;
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al comprobar administradores."
            );

            e.printStackTrace();
        }

        return false;
    }

    // =====================================================
    // CREAR PRIMER ADMINISTRADOR
    // Solo funciona si todavía no existe un ADMIN.
    // =====================================================

    public boolean crearPrimerAdministrador(Usuario usuario) {

        String nombreBloqueo = "brainforall_primer_admin";

        try (Connection conexion =
                DriverManager.getConnection(URL, USER, PASSWORD)) {

            try (PreparedStatement bloqueo =
                    conexion.prepareStatement(
                        "SELECT GET_LOCK(?, 10)"
                    )) {

                bloqueo.setString(1, nombreBloqueo);

                try (ResultSet resultado = bloqueo.executeQuery()) {

                    if (!resultado.next()
                            || resultado.getInt(1) != 1) {

                        System.out.println(
                            "No se pudo obtener el bloqueo inicial."
                        );

                        return false;
                    }
                }
            }

            try {

                conexion.setAutoCommit(false);

                String sqlComprobar =
                    "SELECT COUNT(*) "
                    + "FROM usuario u "
                    + "INNER JOIN rol r ON u.id_rol = r.id_rol "
                    + "WHERE r.nombre = 'ADMIN'";

                try (PreparedStatement consulta =
                        conexion.prepareStatement(sqlComprobar);
                     ResultSet resultado = consulta.executeQuery()) {

                    resultado.next();

                    if (resultado.getInt(1) > 0) {

                        conexion.rollback();

                        System.out.println(
                            "Ya existe un administrador."
                        );

                        return false;
                    }
                }

                int idRol;

                String sqlRol =
                    "SELECT id_rol FROM rol "
                    + "WHERE nombre = 'ADMIN'";

                try (PreparedStatement consulta =
                        conexion.prepareStatement(sqlRol);
                     ResultSet resultado = consulta.executeQuery()) {

                    if (!resultado.next()) {

                        conexion.rollback();

                        System.out.println(
                            "No existe el rol ADMIN."
                        );

                        return false;
                    }

                    idRol = resultado.getInt("id_rol");
                }

                String sqlInsertar =
                    "INSERT INTO usuario "
                    + "(username, email, password, fecha_registro, id_rol) "
                    + "VALUES (?, ?, ?, ?, ?)";

                try (PreparedStatement consulta =
                        conexion.prepareStatement(sqlInsertar)) {

                    consulta.setString(
                        1,
                        usuario.getUsername()
                    );

                    consulta.setString(
                        2,
                        usuario.getEmail()
                    );

                    String hash = PasswordUtil.generarHash(
                        usuario.getPassword()
                    );

                    consulta.setBytes(
                        3,
                        hash.getBytes(
                            java.nio.charset.StandardCharsets.UTF_8
                        )
                    );

                    Date fecha = usuario.getFecha_registro();

                    if (fecha == null) {
                        fecha = new Date();
                    }

                    consulta.setTimestamp(
                        4,
                        new Timestamp(fecha.getTime())
                    );

                    consulta.setInt(5, idRol);

                    consulta.executeUpdate();
                }

                conexion.commit();

                System.out.println(
                    "Primer administrador creado correctamente."
                );

                return true;

            } catch (SQLException e) {

                conexion.rollback();

                throw e;

            } finally {

                conexion.setAutoCommit(true);

                try (PreparedStatement liberar =
                        conexion.prepareStatement(
                            "SELECT RELEASE_LOCK(?)"
                        )) {

                    liberar.setString(1, nombreBloqueo);
                    liberar.executeQuery();
                }
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al crear el primer administrador."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // CREAR OTRO ADMINISTRADOR
    // Requiere una sesión ADMIN activa.
    // =====================================================

    public boolean crearAdministradorPorAdmin(Usuario nuevoUsuario) {

        if (!Sesion.esAdmin() || nuevoUsuario == null) {

            System.out.println(
                "Acceso denegado: se requiere una sesión ADMIN."
            );

            return false;
        }

        int idAdministrador = Sesion.getIdUsuarioActual();

        String sqlVerificar =
            "SELECT COUNT(*) "
            + "FROM usuario u "
            + "INNER JOIN rol r ON u.id_rol = r.id_rol "
            + "WHERE u.id_usuario = ? "
            + "AND r.nombre = 'ADMIN'";

        String sqlInsertar =
            "INSERT INTO usuario "
            + "(username, email, password, fecha_registro, id_rol) "
            + "SELECT ?, ?, ?, ?, r.id_rol "
            + "FROM rol r "
            + "WHERE r.nombre = 'ADMIN'";

        try (Connection conexion =
                DriverManager.getConnection(URL, USER, PASSWORD)) {

            conexion.setAutoCommit(false);

            try {

                try (PreparedStatement consulta =
                        conexion.prepareStatement(sqlVerificar)) {

                    consulta.setInt(1, idAdministrador);

                    try (ResultSet resultado =
                            consulta.executeQuery()) {

                        if (!resultado.next()
                                || resultado.getInt(1) == 0) {

                            conexion.rollback();

                            return false;
                        }
                    }
                }

                try (PreparedStatement consulta =
                        conexion.prepareStatement(sqlInsertar)) {

                    consulta.setString(
                        1,
                        nuevoUsuario.getUsername()
                    );

                    consulta.setString(
                        2,
                        nuevoUsuario.getEmail()
                    );

                    String hash = PasswordUtil.generarHash(
                        nuevoUsuario.getPassword()
                    );

                    consulta.setBytes(
                        3,
                        hash.getBytes(
                            java.nio.charset.StandardCharsets.UTF_8
                        )
                    );

                    Date fecha = nuevoUsuario.getFecha_registro();

                    if (fecha == null) {
                        fecha = new Date();
                    }

                    consulta.setTimestamp(
                        4,
                        new Timestamp(fecha.getTime())
                    );

                    int filas = consulta.executeUpdate();

                    if (filas == 0) {

                        conexion.rollback();

                        return false;
                    }
                }

                conexion.commit();

                System.out.println(
                    "Administrador creado correctamente."
                );

                return true;

            } catch (SQLException e) {

                conexion.rollback();

                throw e;

            } finally {

                conexion.setAutoCommit(true);
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al crear administrador."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // CONSULTAR USUARIOS
    // =====================================================

    public ArrayList<Usuario> consultarUsuarios() {

        ArrayList<Usuario> lista = new ArrayList<>();

        String sql =
            "SELECT u.id_usuario, u.username, u.email, "
            + "u.fecha_registro, r.nombre AS rol "
            + "FROM usuario u "
            + "LEFT JOIN rol r ON u.id_rol = r.id_rol";

        try (Connection conexion =
                DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement consulta =
                conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {

                Usuario usuario = new Usuario();

                usuario.setId_usuario(
                    resultado.getInt("id_usuario")
                );

                usuario.setUsername(
                    resultado.getString("username")
                );

                usuario.setEmail(
                    resultado.getString("email")
                );

                usuario.setFecha_registro(
                    resultado.getTimestamp("fecha_registro")
                );

                usuario.setRol(
                    resultado.getString("rol")
                );

                lista.add(usuario);
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al consultar usuarios."
            );

            e.printStackTrace();
        }

        return lista;
    }

    // =====================================================
    // ACTUALIZAR USUARIO
    // =====================================================

    public boolean actualizarUsuario(Usuario usuario) {

        String password = usuario.getPassword();

        String sql;

        if (password == null || password.isEmpty()) {

            sql =
                "UPDATE usuario SET username = ?, email = ? "
                + "WHERE id_usuario = ?";

        } else {

            sql =
                "UPDATE usuario SET username = ?, email = ?, "
                + "password = ? WHERE id_usuario = ?";
        }

        try (Connection conexion =
                DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setString(1, usuario.getUsername());
            consulta.setString(2, usuario.getEmail());

            if (password == null || password.isEmpty()) {

                consulta.setInt(
                    3,
                    usuario.getId_usuario()
                );

            } else {

                String hash = PasswordUtil.generarHash(password);

                consulta.setBytes(
                    3,
                    hash.getBytes(
                        java.nio.charset.StandardCharsets.UTF_8
                    )
                );

                consulta.setInt(
                    4,
                    usuario.getId_usuario()
                );
            }

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                "Error al actualizar usuario."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // ELIMINAR USUARIO
    // =====================================================

    public boolean eliminarUsuario(int id_usuario) {

        // Verificar que exista una sesión de administrador.
        if (!Sesion.esAdmin()) {

            System.out.println(
                "Acceso denegado: se requiere una sesión ADMIN."
            );

            return false;
        }

        int idAdministradorActual =
            Sesion.getIdUsuarioActual();

        try (Connection conexion =
                DriverManager.getConnection(URL, USER, PASSWORD)) {

            conexion.setAutoCommit(false);

            try {

                // Obtener el rol del usuario y bloquear su registro.
                String sqlRol =
                    "SELECT r.nombre "
                    + "FROM usuario u "
                    + "LEFT JOIN rol r ON u.id_rol = r.id_rol "
                    + "WHERE u.id_usuario = ? "
                    + "FOR UPDATE";

                String rolUsuario;

                try (PreparedStatement consulta =
                        conexion.prepareStatement(sqlRol)) {

                    consulta.setInt(1, id_usuario);

                    try (ResultSet resultado =
                            consulta.executeQuery()) {

                        if (!resultado.next()) {

                            conexion.rollback();

                            System.out.println(
                                "El usuario no existe."
                            );

                            return false;
                        }

                        rolUsuario =
                            resultado.getString("nombre");
                    }
                }

                // No permitir que el administrador se elimine a sí mismo.
                if ("ADMIN".equalsIgnoreCase(rolUsuario)
                        && id_usuario == idAdministradorActual) {

                    conexion.rollback();

                    System.out.println(
                        "No puedes eliminar tu propia cuenta."
                    );

                    return false;
                }

                // Proteger al último administrador.
                if ("ADMIN".equalsIgnoreCase(rolUsuario)) {

                    String sqlContar =
                        "SELECT COUNT(*) "
                        + "FROM usuario u "
                        + "INNER JOIN rol r ON u.id_rol = r.id_rol "
                        + "WHERE r.nombre = 'ADMIN'";

                    try (PreparedStatement consulta =
                            conexion.prepareStatement(sqlContar);
                         ResultSet resultado =
                            consulta.executeQuery()) {

                        if (resultado.next()
                                && resultado.getInt(1) <= 1) {

                            conexion.rollback();

                            System.out.println(
                                "No se puede eliminar al último administrador."
                            );

                            return false;
                        }
                    }
                }

                // Obtener identificadores de los perfiles.
                Integer idAlumno = obtenerIdRelacionado(
                    conexion,
                    "SELECT id_alumno FROM alumno WHERE id_usuario = ?",
                    id_usuario
                );

                Integer idTutor = obtenerIdRelacionado(
                    conexion,
                    "SELECT id_tutor FROM tutor WHERE id_usuario = ?",
                    id_usuario
                );

                Integer idResponsable = obtenerIdRelacionado(
                    conexion,
                    "SELECT id_responsable_cuenta "
                    + "FROM responsable_cuenta WHERE id_usuario = ?",
                    id_usuario
                );

                // Identificar solicitudes relacionadas con el alumno o tutor.
                String condicionSolicitudes =
                    "SELECT id_solicitud "
                    + "FROM solicitud_asesoria "
                    + "WHERE id_alumno = ? "
                    + "OR id_tutor_materia IN "
                    + "(SELECT id_tutor_materia "
                    + "FROM tutormateria WHERE id_tutor = ?)";

                // Eliminar seguimientos.
                String sqlSeguimiento =
                    "DELETE FROM seguimiento "
                    + "WHERE id_alumno = ? "
                    + "OR id_solicitud IN ("
                    + condicionSolicitudes + ")";

                ejecutarDelete(
                    conexion,
                    sqlSeguimiento,
                    idAlumno,
                    idAlumno,
                    idTutor
                );

                // Eliminar costos asociados a las solicitudes.
                String sqlCosto =
                    "DELETE FROM costo "
                    + "WHERE id_solicitud IN ("
                    + condicionSolicitudes + ")";

                ejecutarDelete(
                    conexion,
                    sqlCosto,
                    idAlumno,
                    idTutor
                );

                // Eliminar solicitudes de asesoría.
                String sqlSolicitudes =
                    "DELETE FROM solicitud_asesoria "
                    + "WHERE id_alumno = ? "
                    + "OR id_tutor_materia IN "
                    + "(SELECT id_tutor_materia "
                    + "FROM tutormateria WHERE id_tutor = ?)";

                ejecutarDelete(
                    conexion,
                    sqlSolicitudes,
                    idAlumno,
                    idTutor
                );

                // Eliminar materias relacionadas con el alumno.
                ejecutarDelete(
                    conexion,
                    "DELETE FROM alumno_materia "
                    + "WHERE id_alumno = ?",
                    idAlumno
                );

                // Eliminar registros de responsables relacionados con alumno.
                ejecutarDelete(
                    conexion,
                    "DELETE FROM responsable "
                    + "WHERE id_alumno = ?",
                    idAlumno
                );

                // Eliminar relación entre responsable y alumno.
                ejecutarDelete(
                    conexion,
                    "DELETE FROM responsable_alumno "
                    + "WHERE id_alumno = ? "
                    + "OR id_responsable_cuenta = ?",
                    idAlumno,
                    idResponsable
                );

                // Eliminar horarios del tutor.
                ejecutarDelete(
                    conexion,
                    "DELETE FROM horario WHERE id_tutor = ?",
                    idTutor
                );

                // Eliminar materiales del tutor.
                ejecutarDelete(
                    conexion,
                    "DELETE FROM material WHERE id_tutor = ?",
                    idTutor
                );

                // Eliminar materias asignadas al tutor.
                ejecutarDelete(
                    conexion,
                    "DELETE FROM tutormateria WHERE id_tutor = ?",
                    idTutor
                );

                // Eliminar perfil de alumno.
                ejecutarDelete(
                    conexion,
                    "DELETE FROM alumno WHERE id_usuario = ?",
                    id_usuario
                );

                // Eliminar perfil de tutor.
                ejecutarDelete(
                    conexion,
                    "DELETE FROM tutor WHERE id_usuario = ?",
                    id_usuario
                );

                // Eliminar perfil de responsable.
                ejecutarDelete(
                    conexion,
                    "DELETE FROM responsable_cuenta WHERE id_usuario = ?",
                    id_usuario
                );

                // Eliminar finalmente el usuario.
                ejecutarDelete(
                    conexion,
                    "DELETE FROM usuario WHERE id_usuario = ?",
                    id_usuario
                );

                conexion.commit();

                System.out.println(
                    "Usuario eliminado correctamente."
                );

                return true;

            } catch (SQLException e) {

                conexion.rollback();

                throw e;

            } finally {

                conexion.setAutoCommit(true);
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al eliminar usuario."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // OBTENER ID DE UN PERFIL RELACIONADO
    // =====================================================

    private Integer obtenerIdRelacionado(
            Connection conexion,
            String sql,
            int idUsuario) throws SQLException {

        try (PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setInt(1, idUsuario);

            try (ResultSet resultado =
                    consulta.executeQuery()) {

                if (resultado.next()) {
                    return resultado.getInt(1);
                }

                return null;
            }
        }
    }

    // =====================================================
    // EJECUTAR ELIMINACIONES CON PARÁMETROS
    // =====================================================

    private void ejecutarDelete(
            Connection conexion,
            String sql,
            Integer... parametros) throws SQLException {

        try (PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            for (int i = 0; i < parametros.length; i++) {

                if (parametros[i] == null) {

                    consulta.setNull(
                        i + 1,
                        java.sql.Types.INTEGER
                    );

                } else {

                    consulta.setInt(
                        i + 1,
                        parametros[i]
                    );
                }
            }

            consulta.executeUpdate();
        }
    }

    // =====================================================
    // VERIFICAR USUARIO DUPLICADO
    // =====================================================

    public boolean existeUsuario(String username, String email) {

        String sql =
            "SELECT id_usuario FROM usuario "
            + "WHERE username = ? OR email = ? LIMIT 1";

        try (Connection conexion =
                DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setString(1, username);
            consulta.setString(2, email);

            try (ResultSet resultado = consulta.executeQuery()) {

                return resultado.next();
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al verificar usuario duplicado."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // VERIFICAR OTRO USUARIO
    // =====================================================

    public boolean existeOtroUsuario(
            String username,
            String email,
            int idUsuario) {

        String sql =
            "SELECT id_usuario FROM usuario "
            + "WHERE (username = ? OR email = ?) "
            + "AND id_usuario <> ? LIMIT 1";

        try (Connection conexion =
                DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setString(1, username);
            consulta.setString(2, email);
            consulta.setInt(3, idUsuario);

            try (ResultSet resultado = consulta.executeQuery()) {

                return resultado.next();
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al verificar datos duplicados."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // INICIAR SESIÓN
    // =====================================================

    public Usuario iniciarSesion(
            String username,
            String password) {

        String sql =
            "SELECT u.id_usuario, u.username, u.email, "
            + "u.password, u.fecha_registro, r.nombre AS rol "
            + "FROM usuario u "
            + "LEFT JOIN rol r ON u.id_rol = r.id_rol "
            + "WHERE u.username = ?";

        try (Connection conexion =
                DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement consulta =
                conexion.prepareStatement(sql)) {

            consulta.setString(1, username);

            try (ResultSet resultado = consulta.executeQuery()) {

                if (resultado.next()) {

                    byte[] passwordBytes =
                        resultado.getBytes("password");

                    if (passwordBytes == null) {
                        return null;
                    }

                    String hashGuardado = new String(
                        passwordBytes,
                        java.nio.charset.StandardCharsets.UTF_8
                    );

                    boolean valido =
                        PasswordUtil.verificarPassword(
                            password,
                            hashGuardado
                        );

                    if (valido) {

                        Usuario usuario = new Usuario();

                        usuario.setId_usuario(
                            resultado.getInt("id_usuario")
                        );

                        usuario.setUsername(
                            resultado.getString("username")
                        );

                        usuario.setEmail(
                            resultado.getString("email")
                        );

                        usuario.setFecha_registro(
                            resultado.getTimestamp("fecha_registro")
                        );

                        usuario.setRol(
                            resultado.getString("rol")
                        );

                        return usuario;
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al iniciar sesión."
            );

            e.printStackTrace();
        }

        return null;
    }
}