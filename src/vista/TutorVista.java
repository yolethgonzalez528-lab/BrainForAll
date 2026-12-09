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
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Tutor;
import modelo.Usuario;
import modelo.Validaciones;

import controlador.TutorControlador;
import controlador.UsuarioControlador;

public class TutorVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JComboBox<Usuario> cmbUsuario;

    private JTextField txtNombre;
    private JTextField txtApellidoPaterno;
    private JTextField txtApellidoMaterno;
    private JTextField txtEspecialidad;
    private JTextField txtCorreo;

    private JPasswordField txtContrasena;

    private JButton btnRegistrar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    private TutorControlador tutorControlador;
    private UsuarioControlador usuarioControlador;

    public TutorVista() {

        tutorControlador = new TutorControlador();
        usuarioControlador = new UsuarioControlador();

        setTitle("Registrar tutor");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel titulo = new JLabel("REGISTRAR TUTOR");
        titulo.setHorizontalAlignment(JLabel.CENTER);

        panelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel(new GridLayout(7, 2, 10, 15));

        panelCampos.add(new JLabel("Usuario relacionado:"));
        cmbUsuario = new JComboBox<>();
        panelCampos.add(cmbUsuario);

        panelCampos.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelCampos.add(txtNombre);

        panelCampos.add(new JLabel("Apellido paterno:"));
        txtApellidoPaterno = new JTextField();
        panelCampos.add(txtApellidoPaterno);

        panelCampos.add(new JLabel("Apellido materno:"));
        txtApellidoMaterno = new JTextField();
        panelCampos.add(txtApellidoMaterno);

        panelCampos.add(new JLabel("Especialidad:"));
        txtEspecialidad = new JTextField();
        panelCampos.add(txtEspecialidad);

        panelCampos.add(new JLabel("Correo electrónico:"));
        txtCorreo = new JTextField();
        panelCampos.add(txtCorreo);

        panelCampos.add(new JLabel("Contraseña:"));
        txtContrasena = new JPasswordField();
        panelCampos.add(txtContrasena);

        panelPrincipal.add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        btnRegistrar = new JButton("Registrar");
        btnLimpiar = new JButton("Limpiar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);

        btnRegistrar.addActionListener(e -> registrarTutor());

        btnLimpiar.addActionListener(e -> limpiarCampos());

        btnCerrar.addActionListener(e -> dispose());

        cargarUsuarios();
    }

    private void cargarUsuarios() {

        ArrayList<Usuario> lista =
                usuarioControlador.consultarUsuarios();

        for (Usuario usuario : lista) {
            cmbUsuario.addItem(usuario);
        }

        if (cmbUsuario.getItemCount() == 0) {

            btnRegistrar.setEnabled(false);

            JOptionPane.showMessageDialog(
                this,
                "Primero debes registrar un usuario."
            );
        }
    }

    private void registrarTutor() {

        Usuario usuario = (Usuario) cmbUsuario.getSelectedItem();

        String nombre = txtNombre.getText().trim();
        String apellidoPaterno =
                txtApellidoPaterno.getText().trim();
        String apellidoMaterno =
                txtApellidoMaterno.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();
        String correo = txtCorreo.getText().trim();
        String contrasena =
                new String(txtContrasena.getPassword());

        if (usuario == null || nombre.isEmpty()
                || apellidoPaterno.isEmpty()
                || apellidoMaterno.isEmpty()
                || especialidad.isEmpty()
                || correo.isEmpty()
                || contrasena.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Completa todos los campos."
            );
            return;
        }

        if (!Validaciones.validarCorreo(correo)) {

            JOptionPane.showMessageDialog(
                this,
                "Ingresa un correo electrónico válido."
            );
            return;
        }

        if (!Validaciones.validarPassword(contrasena)) {

            JOptionPane.showMessageDialog(
                this,
                "La contraseña debe tener al menos 8 caracteres."
            );
            return;
        }

        if (tutorControlador.existeTutor(
                correo, usuario.getId_usuario())) {

            JOptionPane.showMessageDialog(
                this,
                "El correo o usuario ya está registrado como tutor."
            );
            return;
        }

        Tutor tutor = new Tutor();

        tutor.setId_usuario(usuario.getId_usuario());
        tutor.setNombre(nombre);
        tutor.setApellido_paterno(apellidoPaterno);
        tutor.setApellido_materno(apellidoMaterno);
        tutor.setEspecialidad(especialidad);
        tutor.setCorreo(correo);
        tutor.setContraseña(contrasena);

        if (tutorControlador.guardarTutor(tutor)) {

            JOptionPane.showMessageDialog(
                this,
                "Tutor registrado correctamente."
            );

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "No fue posible registrar al tutor."
            );
        }
    }

    private void limpiarCampos() {

        txtNombre.setText("");
        txtApellidoPaterno.setText("");
        txtApellidoMaterno.setText("");
        txtEspecialidad.setText("");
        txtCorreo.setText("");
        txtContrasena.setText("");

        if (cmbUsuario.getItemCount() > 0) {
            cmbUsuario.setSelectedIndex(0);
        }
    }
}