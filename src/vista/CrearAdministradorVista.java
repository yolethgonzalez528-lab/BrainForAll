package vista;

import java.awt.GridLayout;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import controlador.UsuarioControlador;
import modelo.Usuario;
import modelo.Sesion;

public class CrearAdministradorVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtUsername;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmarPassword;

    private UsuarioControlador controlador;

    public CrearAdministradorVista() {

        controlador = new UsuarioControlador();

        setTitle("Brain For All - Crear administrador");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        if (!Sesion.esAdmin()) {

            JOptionPane.showMessageDialog(
                this,
                "Acceso denegado. Solo los administradores pueden crear cuentas ADMIN."
            );

            dispose();
            return;
        }

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 15));

        panel.add(new JLabel("Nombre de usuario:"));
        txtUsername = new JTextField();
        panel.add(txtUsername);

        panel.add(new JLabel("Correo electrónico:"));
        txtEmail = new JTextField();
        panel.add(txtEmail);

        panel.add(new JLabel("Contraseña:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        panel.add(new JLabel("Confirmar contraseña:"));
        txtConfirmarPassword = new JPasswordField();
        panel.add(txtConfirmarPassword);

        JButton btnCrear = new JButton("Crear administrador");
        JButton btnCancelar = new JButton("Cancelar");

        panel.add(btnCrear);
        panel.add(btnCancelar);

        add(panel);

        btnCrear.addActionListener(e -> crearAdministrador());

        btnCancelar.addActionListener(e -> dispose());
    }

    private void crearAdministrador() {

        if (!Sesion.esAdmin()) {

            JOptionPane.showMessageDialog(
                this,
                "Tu sesión no tiene permisos de administrador."
            );

            dispose();
            return;
        }

        String username = txtUsername.getText().trim();
        String email = txtEmail.getText().trim();

        String password = new String(
            txtPassword.getPassword()
        );

        String confirmarPassword = new String(
            txtConfirmarPassword.getPassword()
        );

        if (username.isEmpty()
                || email.isEmpty()
                || password.isEmpty()
                || confirmarPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Completa todos los campos."
            );

            return;
        }

        if (!username.matches("[a-zA-Z0-9_]{3,30}")) {

            JOptionPane.showMessageDialog(
                this,
                "El usuario debe tener entre 3 y 30 caracteres. "
                + "Solo puede contener letras, números y guion bajo."
            );

            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            JOptionPane.showMessageDialog(
                this,
                "Ingresa un correo electrónico válido."
            );

            return;
        }

        if (password.length() < 8) {

            JOptionPane.showMessageDialog(
                this,
                "La contraseña debe tener al menos 8 caracteres."
            );

            return;
        }

        if (!password.equals(confirmarPassword)) {

            JOptionPane.showMessageDialog(
                this,
                "Las contraseñas no coinciden."
            );

            return;
        }

        if (controlador.existeUsuario(username, email)) {

            JOptionPane.showMessageDialog(
                this,
                "El nombre de usuario o correo ya está registrado."
            );

            return;
        }

        Usuario nuevoUsuario = new Usuario();

        nuevoUsuario.setUsername(username);
        nuevoUsuario.setEmail(email);
        nuevoUsuario.setPassword(password);
        nuevoUsuario.setFecha_registro(new Date());

        boolean creado =
            controlador.crearAdministradorPorAdmin(nuevoUsuario);

        if (creado) {

            JOptionPane.showMessageDialog(
                this,
                "Administrador creado correctamente."
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "No se pudo crear el administrador. "
                + "Verifica los datos e inténtalo nuevamente."
            );
        }
    }
}