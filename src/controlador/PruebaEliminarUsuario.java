package controlador;

public class PruebaEliminarUsuario {

    public static void main(String[] args) {

        UsuarioControlador controlador = new UsuarioControlador();

        int id_usuario = 1;

        boolean resultado = controlador.eliminarUsuario(id_usuario);

        if (resultado) {
            System.out.println("Usuario eliminado correctamente.");
        } else {
            System.out.println("No se pudo eliminar el usuario.");
        }
    }
}