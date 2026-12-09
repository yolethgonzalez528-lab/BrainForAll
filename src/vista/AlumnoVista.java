package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;

import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Alumno;
import modelo.Usuario;
import controlador.AlumnoControlador;
import controlador.UsuarioControlador;

public class AlumnoVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<Usuario> cmbUsuario;

    private JTextField txtNombre;
    private JTextField txtApellidoPaterno;
    private JTextField txtApellidoMaterno;
    private JTextField txtGrupo;
    private JTextField txtSemestre;

    private JButton btnRegistrar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    private AlumnoControlador controlador;
    private UsuarioControlador usuarioControlador;

    public AlumnoVista() {

        controlador = new AlumnoControlador();
        usuarioControlador = new UsuarioControlador();

        setTitle("Brain for All - Registro de alumnos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 430);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        JLabel titulo = new JLabel(
            "REGISTRO DE ALUMNOS",
            JLabel.CENTER
        );

        contentPane.add(titulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel(
            new GridLayout(6, 2, 10, 15)
        );

        // USUARIO ASOCIADO
        panelCampos.add(new JLabel("Usuario asociado:"));

        cmbUsuario = new JComboBox<>();
        panelCampos.add(cmbUsuario);

        // NOMBRE
        panelCampos.add(new JLabel("Nombre:"));

        txtNombre = new JTextField();
        panelCampos.add(txtNombre);

        // APELLIDO PATERNO
        panelCampos.add(new JLabel("Apellido paterno:"));

        txtApellidoPaterno = new JTextField();
        panelCampos.add(txtApellidoPaterno);

        // APELLIDO MATERNO
        panelCampos.add(new JLabel("Apellido materno:"));

        txtApellidoMaterno = new JTextField();
        panelCampos.add(txtApellidoMaterno);

        // GRUPO
        panelCampos.add(new JLabel("Grupo:"));

        txtGrupo = new JTextField();
        panelCampos.add(txtGrupo);

        // SEMESTRE
        panelCampos.add(new JLabel("Semestre:"));

        txtSemestre = new JTextField();
        panelCampos.add(txtSemestre);

        contentPane.add(panelCampos, BorderLayout.CENTER);

        // BOTONES
        JPanel panelBotones = new JPanel(new FlowLayout());

        btnRegistrar = new JButton("Registrar");
        btnLimpiar = new JButton("Limpiar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        // EVENTOS
        btnRegistrar.addActionListener(e -> registrarAlumno());

        btnLimpiar.addActionListener(e -> limpiarCampos());

        btnCerrar.addActionListener(e -> dispose());

        // CARGAR USUARIOS
        cargarUsuarios();

    }

    // CARGAR USUARIOS REGISTRADOS
    private void cargarUsuarios() {

        ArrayList<Usuario> lista =
            usuarioControlador.consultarUsuarios();

        cmbUsuario.removeAllItems();

        for (Usuario usuario : lista) {
            cmbUsuario.addItem(usuario);
        }

        if (lista.isEmpty()) {

            btnRegistrar.setEnabled(false);

            JOptionPane.showMessageDialog(this,
                "No hay usuarios registrados. Primero debes crear una cuenta.");

        }

    }

    // REGISTRAR ALUMNO
    private void registrarAlumno() {

        if (cmbUsuario.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(this,
                "Selecciona un usuario.");

            return;
        }

        String nombre = txtNombre.getText().trim();
        String apellidoPaterno = txtApellidoPaterno.getText().trim();
        String apellidoMaterno = txtApellidoMaterno.getText().trim();
        String grupo = txtGrupo.getText().trim();
        String semestreTexto = txtSemestre.getText().trim();

        if (nombre.isEmpty() || apellidoPaterno.isEmpty()
                || apellidoMaterno.isEmpty()
                || grupo.isEmpty() || semestreTexto.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Completa todos los campos.");

            return;
        }

        int semestre;

        try {

            semestre = Integer.parseInt(semestreTexto);

            if (semestre <= 0) {

                JOptionPane.showMessageDialog(this,
                    "El semestre debe ser un número mayor que cero.");

                return;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "El semestre debe contener solamente números.");

            return;
        }

        Usuario usuario = (Usuario) cmbUsuario.getSelectedItem();

        Alumno alumno = new Alumno();

        alumno.setId_usuario(usuario.getId_usuario());
        alumno.setNombre(nombre);
        alumno.setApellido_paterno(apellidoPaterno);
        alumno.setApellido_materno(apellidoMaterno);
        alumno.setGrupo(grupo);
        alumno.setSemestre(semestre);

        boolean resultado = controlador.guardarAlumno(alumno);

        if (resultado) {

            JOptionPane.showMessageDialog(this,
                "Alumno registrado correctamente.");

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(this,
                "Error al registrar el alumno.");

        }

    }

    // LIMPIAR CAMPOS
    private void limpiarCampos() {

        txtNombre.setText("");
        txtApellidoPaterno.setText("");
        txtApellidoMaterno.setText("");
        txtGrupo.setText("");
        txtSemestre.setText("");

        cmbUsuario.setSelectedIndex(-1);

    }

}