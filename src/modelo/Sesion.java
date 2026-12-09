package modelo;

public class Sesion {

    private static Usuario usuarioActual;

    // Iniciar sesión
    public static void iniciar(Usuario usuario) {
        usuarioActual = usuario;
    }

    // Obtener usuario actual
    public static Usuario getUsuarioActual() {
        return usuarioActual;
    }

    // Obtener rol actual
    public static String getRolActual() {

        if (usuarioActual == null) {
            return null;
        }

        return usuarioActual.getRol();
    }

    // Obtener ID del usuario actual
    public static int getIdUsuarioActual() {

        if (usuarioActual == null) {
            return -1;
        }

        return usuarioActual.getId_usuario();
    }

    // Comprobar si existe una sesión
    public static boolean haySesion() {
        return usuarioActual != null;
    }

    // Comprobar si es administrador
    public static boolean esAdmin() {

        return usuarioActual != null
            && "ADMIN".equals(usuarioActual.getRol());
    }

    // Cerrar sesión
    public static void cerrar() {
        usuarioActual = null;
    }
}