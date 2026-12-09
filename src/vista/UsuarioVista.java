package vista;

import java.awt.EventQueue;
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

public class UsuarioVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JTextField txtUsername;
    private JTextField txtEmail;
    private JPasswordField txtPassword;

    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnVolver;

    private UsuarioControlador controlador;

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {

            try {

                UsuarioVista frame = new UsuarioVista();
                frame.setVisible(true);

            } catch (Exception e) {

                e.printStackTrace();

            }

        });

    }

    public UsuarioVista() {

        controlador = new UsuarioControlador();

        setTitle("Brain for All - Registro de usuarios");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        JLabel titulo = new JLabel(
            "REGISTRO DE USUARIOS",
            JLabel.CENTER
        );

        contentPane.add(titulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel(
            new GridLayout(3, 2, 10, 15)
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

        contentPane.add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        btnGuardar = new JButton("Guardar");
        btnLimpiar = new JButton("Limpiar");
        btnVolver = new JButton("Volver al inicio de sesión");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnVolver);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardarUsuario());

        btnLimpiar.addActionListener(e -> limpiarCampos());
        
        btnVolver.addActionListener(e -> {
            dispose();
        });

    }

    
    private void guardarUsuario() {

        String username = txtUsername.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());

      
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Completa todos los campos.");

            return;
        }

 
        if (!Validaciones.validarUsername(username)) {

            JOptionPane.showMessageDialog(this,
                "El nombre de usuario debe tener entre 3 y 30 caracteres. Solo se permiten letras, números y guion bajo.");

            return;
        }

        if (!Validaciones.validarCorreo(email)) {

            JOptionPane.showMessageDialog(this,
                "Introduce un correo electrónico válido.");

            return;
        }

  
        if (!Validaciones.validarPassword(password)) {

            JOptionPane.showMessageDialog(this,
                "La contraseña debe tener al menos 8 caracteres.");

            return;
            
        }
     
        if (controlador.existeUsuario(username, email)) {

            JOptionPane.showMessageDialog(this,
                "El nombre de usuario o correo electrónico ya están registrados.");

            return;
        }


        Usuario usuario = new Usuario();

        usuario.setUsername(username);
        usuario.setEmail(email);
        usuario.setPassword(password);
        usuario.setFecha_registro(new Date());

        // GUARDAR EN LA BASE DE DATOS
        boolean resultado = controlador.guardarUsuario(usuario);

        if (resultado) {

            JOptionPane.showMessageDialog(this,
                "Usuario registrado correctamente.");

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(this,
                "Error al registrar el usuario.");

        }

    }

  
    private void limpiarCampos() {

        txtUsername.setText("");
        txtEmail.setText("");
        txtPassword.setText("");

    }

}