package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Usuario;
import modelo.Validaciones;
import controlador.UsuarioControlador;

public class ConfiguracionInicialAdminVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JTextField txtUsername;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmarPassword;

    private UsuarioControlador controlador;

    public ConfiguracionInicialAdminVista() {

        controlador = new UsuarioControlador();

        setTitle("Brain For All - Configuración inicial");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 350);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(
            new EmptyBorder(20, 20, 20, 20)
        );

        setContentPane(contentPane);

        JLabel titulo = new JLabel(
            "REGISTRO DEL PRIMER ADMINISTRADOR",
            JLabel.CENTER
        );

        contentPane.add(titulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel(
            new GridLayout(4, 2, 10, 15)
        );

        panelCampos.add(new JLabel("Nombre de usuario:"));

        txtUsername = new JTextField();
        panelCampos.add(txtUsername);

        panelCampos.add(new JLabel("Correo electrónico:"));

        txtEmail = new JTextField();
        panelCampos.add(txtEmail);

        panelCampos.add(new JLabel("Contraseña:"));

        txtPassword = new JPasswordField();
        panelCampos.add(txtPassword);

        panelCampos.add(new JLabel("Confirmar contraseña:"));

        txtConfirmarPassword = new JPasswordField();
        panelCampos.add(txtConfirmarPassword);

        contentPane.add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnCrear = new JButton(
            "Crear administrador"
        );

        JButton btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnCrear);
        panelBotones.add(btnLimpiar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        btnCrear.addActionListener(
            e -> crearAdministrador()
        );

        btnLimpiar.addActionListener(
            e -> limpiarCampos()
        );
    }

    private void crearAdministrador() {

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

        if (!Validaciones.validarUsername(username)) {

            JOptionPane.showMessageDialog(
                this,
                "El nombre de usuario debe tener entre 3 y 30 "
                + "caracteres. Solo se permiten letras, números "
                + "y guion bajo."
            );

            return;
        }

        if (!Validaciones.validarCorreo(email)) {

            JOptionPane.showMessageDialog(
                this,
                "Introduce un correo electrónico válido."
            );

            return;
        }

        if (!Validaciones.validarPassword(password)) {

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
                "El nombre de usuario o correo ya están registrados."
            );

            return;
        }

        Usuario administrador = new Usuario();

        administrador.setUsername(username);
        administrador.setEmail(email);
        administrador.setPassword(password);
        administrador.setFecha_registro(new Date());

        boolean resultado =
            controlador.crearPrimerAdministrador(administrador);

        if (resultado) {

            JOptionPane.showMessageDialog(
                this,
                "Primer administrador creado correctamente."
            );

            LoginVista login = new LoginVista();
            login.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "No se pudo crear el administrador. "
                + "Es posible que ya exista uno o haya ocurrido "
                + "un error de conexión."
            );
        }
    }

    private void limpiarCampos() {

        txtUsername.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        txtConfirmarPassword.setText("");
    }
}