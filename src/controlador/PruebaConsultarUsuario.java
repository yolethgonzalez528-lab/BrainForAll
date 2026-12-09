package controlador;

import java.util.ArrayList;
import modelo.Usuario;

public class PruebaConsultarUsuario {

    public static void main(String[] args) {

        UsuarioControlador controlador = new UsuarioControlador();

        ArrayList<Usuario> lista = controlador.consultarUsuarios();

        if (lista.isEmpty()) {

            System.out.println("No hay usuarios registrados.");

        } else {

            System.out.println("===== USUARIOS REGISTRADOS =====");

            for (Usuario usuario : lista) {

                System.out.println("ID: " + usuario.getId_usuario());
                System.out.println("Usuario: " + usuario.getUsername());
                System.out.println("Correo: " + usuario.getEmail());
                System.out.println("Fecha de registro: " + usuario.getFecha_registro());

                System.out.println("-------------------------------");
            }
        }
    }
}