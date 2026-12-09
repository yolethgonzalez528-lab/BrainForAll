package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Sesion;
import modelo.Usuario;

import controlador.UsuarioControlador;
import controlador.TutorAprobacionControlador;

public class LoginVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    private UsuarioControlador controlador;

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {

            UsuarioControlador controlador = new UsuarioControlador();

            if (controlador.existeAdministrador()) {

                LoginVista ventana = new LoginVista();
                ventana.setVisible(true);

            } else {

                ConfiguracionInicialAdminVista configuracion =
                        new ConfiguracionInicialAdminVista();

                configuracion.setVisible(true);
            }
        });
    }

    public LoginVista() {

        controlador = new UsuarioControlador();

        setTitle("Brain For All - Inicio de sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 400, 250);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));

        setContentPane(contentPane);

        JLabel titulo = new JLabel(
                "INICIAR SESIÓN",
                JLabel.CENTER
        );

        contentPane.add(titulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel(
                new GridLayout(2, 2, 10, 15)
        );

        panelCampos.add(new JLabel("Nombre de usuario:"));

        txtUsername = new JTextField();
        panelCampos.add(txtUsername);

        panelCampos.add(new JLabel("Contraseña:"));

        txtPassword = new JPasswordField();
        panelCampos.add(txtPassword);

        contentPane.add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnIngresar = new JButton("Iniciar sesión");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCrearCuenta = new JButton("Crear cuenta");

        panelBotones.add(btnIngresar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCrearCuenta);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        btnIngresar.addActionListener(e -> iniciarSesion());

        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCrearCuenta.addActionListener(e -> {
            RegistroCuentaVista registro = new RegistroCuentaVista();
            registro.setVisible(true);
        });
    }

    private void iniciarSesion() {

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Completa todos los campos."
            );

            return;
        }

        Usuario usuario = controlador.iniciarSesion(
                username,
                password
        );

        if (usuario == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Nombre de usuario o contraseña incorrectos."
            );

            return;
        }

        String rol = usuario.getRol();

        if (rol == null || rol.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Tu cuenta todavía no tiene un rol asignado. "
                    + "Contacta al administrador."
            );

            return;
        }

        Sesion.iniciar(usuario);

        switch (rol) {

            case "ADMIN":

                JOptionPane.showMessageDialog(
                        this,
                        "Bienvenido, administrador."
                );

                MenuPrincipalVista menuAdmin =
                        new MenuPrincipalVista();

                menuAdmin.setVisible(true);
                dispose();

                break;

            case "ALUMNO":

                JOptionPane.showMessageDialog(
                        this,
                        "Bienvenido al espacio del alumno."
                );

                MenuAlumnoVista menuAlumno =
                        new MenuAlumnoVista();

                menuAlumno.setVisible(true);
                dispose();

                break;

            case "TUTOR":

                TutorAprobacionControlador aprobacion =
                        new TutorAprobacionControlador();

                String estado = aprobacion.consultarEstado(
                        Sesion.getIdUsuarioActual()
                );

                if ("Pendiente".equalsIgnoreCase(estado)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Tu cuenta de tutor todavía está pendiente "
                            + "de aprobación por parte del administrador."
                    );

                    Sesion.cerrar();
                    return;
                }

                if ("Rechazado".equalsIgnoreCase(estado)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Tu solicitud de registro como tutor fue rechazada. "
                            + "Contacta al administrador."
                    );

                    Sesion.cerrar();
                    return;
                }

                if (!"Aprobado".equalsIgnoreCase(estado)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "No se pudo verificar la aprobación de tu cuenta. "
                            + "Contacta al administrador."
                    );

                    Sesion.cerrar();
                    return;
                }

                JOptionPane.showMessageDialog(
                        this,
                        "Bienvenido, tutor."
                );

                MenuTutorVista menuTutor =
                        new MenuTutorVista();

                menuTutor.setVisible(true);
                dispose();

                break;

            case "RESPONSABLE":

                JOptionPane.showMessageDialog(
                        this,
                        "Bienvenido, responsable."
                );

                Sesion.cerrar();

                break;

            default:

                JOptionPane.showMessageDialog(
                        this,
                        "Rol no reconocido. Acceso denegado."
                );

                Sesion.cerrar();

                break;
        }
    }

    private void limpiarCampos() {

        txtUsername.setText("");
        txtPassword.setText("");
    }
}