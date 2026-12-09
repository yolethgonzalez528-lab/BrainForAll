package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;
import modelo.Validaciones;

import modelo.Usuario;
import controlador.UsuarioControlador;

public class ActualizarUsuarioVista extends JFrame {
	
	public static void main(String[] args) {
	    java.awt.EventQueue.invokeLater(() -> {
	        ActualizarUsuarioVista ventana = new ActualizarUsuarioVista();
	        ventana.setVisible(true);
	    });
	}

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<Usuario> cmbUsuarios;
    private JTextField txtUsername;
    private JTextField txtEmail;
    private JPasswordField txtPassword;

    private UsuarioControlador controlador;

    public ActualizarUsuarioVista() {

        controlador = new UsuarioControlador();

        setTitle("Brain for All - Actualizar usuario");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 350);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        JLabel titulo = new JLabel("ACTUALIZAR USUARIO", JLabel.CENTER);
        contentPane.add(titulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 10, 15));

        panelCampos.add(new JLabel("Seleccionar usuario:"));

        cmbUsuarios = new JComboBox<>();
        panelCampos.add(cmbUsuarios);

        panelCampos.add(new JLabel("Nombre de usuario:"));
        txtUsername = new JTextField();
        panelCampos.add(txtUsername);

        panelCampos.add(new JLabel("Correo electrónico:"));
        txtEmail = new JTextField();
        panelCampos.add(txtEmail);

        panelCampos.add(new JLabel("Nueva contraseña:"));
        txtPassword = new JPasswordField();
        panelCampos.add(txtPassword);

        contentPane.add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnActualizar = new JButton("Actualizar");
        JButton btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        cmbUsuarios.addActionListener(e -> cargarDatosUsuario());

        btnActualizar.addActionListener(e -> actualizarUsuario());

        btnCerrar.addActionListener(e -> dispose());

        cargarListaUsuarios();
    }

    private void cargarListaUsuarios() {

        cmbUsuarios.removeAllItems();

        ArrayList<Usuario> lista = controlador.consultarUsuarios();

        for (Usuario usuario : lista) {
            cmbUsuarios.addItem(usuario);
        }

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No hay usuarios registrados.");
        }
    }

    private void cargarDatosUsuario() {

        Usuario usuario = (Usuario) cmbUsuarios.getSelectedItem();

        if (usuario != null) {
            txtUsername.setText(usuario.getUsername());
            txtEmail.setText(usuario.getEmail());
            txtPassword.setText("");
        }
    }

    private void actualizarUsuario() {

        Usuario usuario = (Usuario) cmbUsuarios.getSelectedItem();

        if (usuario == null) {
            JOptionPane.showMessageDialog(this,
                "Selecciona un usuario.");
            return;
        }

        String username = txtUsername.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());

        // VALIDAR CAMPOS VACÍOS
        if (username.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Completa el nombre de usuario y el correo electrónico.");
            return;
        
        }

        // VALIDAR NOMBRE DE USUARIO
        if (!Validaciones.validarUsername(username)) {
            JOptionPane.showMessageDialog(this,
                "El nombre de usuario debe tener entre 3 y 30 caracteres. Solo se permiten letras, números y guion bajo.");
            return;
        }

        // VALIDAR CORREO
        if (!Validaciones.validarCorreo(email)) {
            JOptionPane.showMessageDialog(this,
                "Introduce un correo electrónico válido.");
            return;
        }

        // VALIDAR CONTRASEÑA
        if (!password.isEmpty() && !Validaciones.validarPassword(password)) {
            JOptionPane.showMessageDialog(this,
                "La nueva contraseña debe tener al menos 8 caracteres.");
            return;
        
        }

        // VERIFICAR DATOS DUPLICADOS
        if (controlador.existeOtroUsuario(
                username, email, usuario.getId_usuario())) {

            JOptionPane.showMessageDialog(this,
                "El nombre de usuario o correo electrónico ya pertenecen a otro usuario.");
            return;
        }

        // ACTUALIZAR DATOS
        usuario.setUsername(username);
        usuario.setEmail(email);
        usuario.setPassword(password);

        boolean resultado = controlador.actualizarUsuario(usuario);

        if (resultado) {

            JOptionPane.showMessageDialog(this,
                "Usuario actualizado correctamente.");

            cargarListaUsuarios();

        } else {

            JOptionPane.showMessageDialog(this,
                "No se pudo actualizar el usuario.");

        }
    }
}