package controlador;

import java.sql.Connection;

public class PruebaConexion {

    public static void main(String[] args) {

        UsuarioControlador conexion = new UsuarioControlador();

        Connection con = conexion.conectar();

        if (con != null) {
            System.out.println("¡Conexión exitosa con BrainForAll!");
        } else {
            System.out.println("No se pudo conectar con la base de datos.");
        }

    }
}