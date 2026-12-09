package modelo;

public class Validaciones {


    public static boolean validarCorreo(String correo) {

        if (correo == null || correo.trim().isEmpty()) {
            return false;
        }

        String patron = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        return correo.matches(patron);
    }


    public static boolean validarUsername(String username) {

        if (username == null || username.trim().isEmpty()) {
            return false;
        }

        return username.matches("^[a-zA-Z0-9_]{3,30}$");
    }

  
    public static boolean validarPassword(String password) {

        if (password == null || password.length() < 8) {
            return false;
        }

        return true;
    }
}