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

public class ActualizarTutorVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JComboBox<Tutor> cmbTutor;
    private JComboBox<Usuario> cmbUsuario;

    private JTextField txtNombre;
    private JTextField txtApellidoPaterno;
    private JTextField txtApellidoMaterno;
    private JTextField txtEspecialidad;
    private JTextField txtCorreo;

    private JPasswordField txtContrasena;

    private JButton btnActualizar;
    private JButton btnCerrar;

    private TutorControlador tutorControlador;
    private UsuarioControlador usuarioControlador;

    private boolean cargando = false;

    public ActualizarTutorVista() {

        tutorControlador = new TutorControlador();
        usuarioControlador = new UsuarioControlador();

        setTitle("Actualizar tutor");
        setSize(550, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel titulo = new JLabel("ACTUALIZAR TUTOR");
        titulo.setHorizontalAlignment(JLabel.CENTER);

        panelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel(new GridLayout(8, 2, 10, 12));

        panelCampos.add(new JLabel("Seleccionar tutor:"));
        cmbTutor = new JComboBox<>();
        panelCampos.add(cmbTutor);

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

        panelCampos.add(new JLabel("Nueva contraseña (opcional):"));
        txtContrasena = new JPasswordField();
        panelCampos.add(txtContrasena);

        panelPrincipal.add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        btnActualizar = new JButton("Actualizar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);

        cmbTutor.addActionListener(e -> {
            if (!cargando) {
                cargarDatosTutor();
            }
        });

        btnActualizar.addActionListener(e -> actualizarTutor());

        btnCerrar.addActionListener(e -> dispose());

        cargarUsuarios();
        cargarTutores();
    }

    private void cargarUsuarios() {

        ArrayList<Usuario> lista =
                usuarioControlador.consultarUsuarios();

        for (Usuario usuario : lista) {
            cmbUsuario.addItem(usuario);
        }
    }

    private void cargarTutores() {

        cargando = true;

        cmbTutor.removeAllItems();

        ArrayList<Tutor> lista =
                tutorControlador.consultarTutores();

        for (Tutor tutor : lista) {
            cmbTutor.addItem(tutor);
        }

        cargando = false;

        if (cmbTutor.getItemCount() > 0) {

            btnActualizar.setEnabled(true);
            cargarDatosTutor();

        } else {

            btnActualizar.setEnabled(false);

            limpiarCampos();

            JOptionPane.showMessageDialog(
                this,
                "No hay tutores registrados."
            );
        }
    }

    private void cargarDatosTutor() {

        Tutor tutor = (Tutor) cmbTutor.getSelectedItem();

        if (tutor == null) {
            return;
        }

        txtNombre.setText(tutor.getNombre());
        txtApellidoPaterno.setText(tutor.getApellido_paterno());
        txtApellidoMaterno.setText(tutor.getApellido_materno());
        txtEspecialidad.setText(tutor.getEspecialidad());
        txtCorreo.setText(tutor.getCorreo());

        txtContrasena.setText("");

        for (int i = 0; i < cmbUsuario.getItemCount(); i++) {

            Usuario usuario = cmbUsuario.getItemAt(i);

            if (usuario.getId_usuario() == tutor.getId_usuario()) {

                cmbUsuario.setSelectedIndex(i);
                break;
            }
        }
    }

    private void actualizarTutor() {

        Tutor tutor = (Tutor) cmbTutor.getSelectedItem();
        Usuario usuario = (Usuario) cmbUsuario.getSelectedItem();

        if (tutor == null || usuario == null) {

            JOptionPane.showMessageDialog(
                this,
                "Selecciona un tutor y un usuario."
            );
            return;
        }

        String nombre = txtNombre.getText().trim();
        String apellidoPaterno =
                txtApellidoPaterno.getText().trim();
        String apellidoMaterno =
                txtApellidoMaterno.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();
        String correo = txtCorreo.getText().trim();
        String contrasena =
                new String(txtContrasena.getPassword());

        if (nombre.isEmpty()
                || apellidoPaterno.isEmpty()
                || apellidoMaterno.isEmpty()
                || especialidad.isEmpty()
                || correo.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Completa todos los campos obligatorios."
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

        if (!contrasena.isEmpty()
                && !Validaciones.validarPassword(contrasena)) {

            JOptionPane.showMessageDialog(
                this,
                "La nueva contraseña debe tener al menos 8 caracteres."
            );
            return;
        }

        if (tutorControlador.existeOtroTutor(
                correo, usuario.getId_usuario(),
                tutor.getId_tutor())) {

            JOptionPane.showMessageDialog(
                this,
                "El correo o usuario ya pertenece a otro tutor."
            );
            return;
        }

        tutor.setId_usuario(usuario.getId_usuario());
        tutor.setNombre(nombre);
        tutor.setApellido_paterno(apellidoPaterno);
        tutor.setApellido_materno(apellidoMaterno);
        tutor.setEspecialidad(especialidad);
        tutor.setCorreo(correo);
        tutor.setContraseña(contrasena);

        if (tutorControlador.actualizarTutor(tutor)) {

            JOptionPane.showMessageDialog(
                this,
                "Tutor actualizado correctamente."
            );

            cargarTutores();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "No fue posible actualizar al tutor."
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
    }
}