package modelo;

import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    private static final int ITERACIONES = 210000;
    private static final int LONGITUD_CLAVE = 256;
    private static final int LONGITUD_SAL = 16;

    public static String generarHash(String password) {

        try {

            SecureRandom random = new SecureRandom();

            byte[] sal = new byte[LONGITUD_SAL];
            random.nextBytes(sal);

            KeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                sal,
                ITERACIONES,
                LONGITUD_CLAVE
            );

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return ITERACIONES + ":"
                + Base64.getEncoder().encodeToString(sal) + ":"
                + Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {

            throw new RuntimeException("Error al proteger la contraseña.", e);

        }
    }

    public static boolean verificarPassword(String password, String hashGuardado) {

        try {

            String[] partes = hashGuardado.split(":");

            int iteraciones = Integer.parseInt(partes[0]);

            byte[] sal = Base64.getDecoder().decode(partes[1]);
            byte[] hashOriginal = Base64.getDecoder().decode(partes[2]);

            KeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                sal,
                iteraciones,
                hashOriginal.length * 8
            );

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hashNuevo = factory.generateSecret(spec).getEncoded();

            return java.security.MessageDigest.isEqual(
                hashOriginal,
                hashNuevo
            );

        } catch (Exception e) {

            return false;

        }
    }
}