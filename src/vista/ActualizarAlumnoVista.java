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

public class ActualizarAlumnoVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<Alumno> cmbAlumno;
    private JComboBox<Usuario> cmbUsuario;

    private JTextField txtNombre;
    private JTextField txtApellidoPaterno;
    private JTextField txtApellidoMaterno;
    private JTextField txtGrupo;
    private JTextField txtSemestre;

    private JButton btnActualizar;
    private JButton btnCerrar;

    private AlumnoControlador controlador;
    private UsuarioControlador usuarioControlador;

    public ActualizarAlumnoVista() {

        controlador = new AlumnoControlador();
        usuarioControlador = new UsuarioControlador();

        setTitle("Brain for All - Actualizar alumnos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(550, 500);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        JLabel titulo = new JLabel(
            "ACTUALIZAR ALUMNOS",
            JLabel.CENTER
        );

        contentPane.add(titulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel(
            new GridLayout(7, 2, 10, 12)
        );

        // SELECCIONAR ALUMNO
        panelCampos.add(new JLabel("Seleccionar alumno:"));

        cmbAlumno = new JComboBox<>();
        panelCampos.add(cmbAlumno);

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

        btnActualizar = new JButton("Actualizar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        // EVENTOS
        cmbAlumno.addActionListener(e -> cargarDatosAlumno());

        btnActualizar.addActionListener(e -> actualizarAlumno());

        btnCerrar.addActionListener(e -> dispose());

        // CARGAR INFORMACIÓN
        cargarUsuarios();
        cargarAlumnos();

    }

    // CARGAR USUARIOS
    private void cargarUsuarios() {

        ArrayList<Usuario> lista =
            usuarioControlador.consultarUsuarios();

        cmbUsuario.removeAllItems();

        for (Usuario usuario : lista) {
            cmbUsuario.addItem(usuario);
        }

    }

    // CARGAR ALUMNOS
    private void cargarAlumnos() {

        ArrayList<Alumno> lista =
            controlador.consultarAlumnos();

        cmbAlumno.removeAllItems();

        for (Alumno alumno : lista) {
            cmbAlumno.addItem(alumno);
        }

        if (lista.isEmpty()) {

            btnActualizar.setEnabled(false);

            JOptionPane.showMessageDialog(this,
                "No hay alumnos registrados.");

        }

    }

    // MOSTRAR DATOS DEL ALUMNO SELECCIONADO
    private void cargarDatosAlumno() {

        Alumno alumno = (Alumno) cmbAlumno.getSelectedItem();

        if (alumno == null) {
            return;
        }

        txtNombre.setText(alumno.getNombre());
        txtApellidoPaterno.setText(alumno.getApellido_paterno());
        txtApellidoMaterno.setText(alumno.getApellido_materno());
        txtGrupo.setText(alumno.getGrupo());
        txtSemestre.setText(String.valueOf(alumno.getSemestre()));

        for (int i = 0; i < cmbUsuario.getItemCount(); i++) {

            Usuario usuario = cmbUsuario.getItemAt(i);

            if (usuario.getId_usuario() == alumno.getId_usuario()) {

                cmbUsuario.setSelectedIndex(i);
                break;

            }

        }

    }

    // ACTUALIZAR ALUMNO
    private void actualizarAlumno() {

        Alumno alumno = (Alumno) cmbAlumno.getSelectedItem();

        Usuario usuario = (Usuario) cmbUsuario.getSelectedItem();

        if (alumno == null || usuario == null) {

            JOptionPane.showMessageDialog(this,
                "Selecciona un alumno y un usuario.");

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
                    "El semestre debe ser mayor que cero.");

                return;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "El semestre debe contener solamente números.");

            return;
        }

        alumno.setId_usuario(usuario.getId_usuario());
        alumno.setNombre(nombre);
        alumno.setApellido_paterno(apellidoPaterno);
        alumno.setApellido_materno(apellidoMaterno);
        alumno.setGrupo(grupo);
        alumno.setSemestre(semestre);

        boolean resultado = controlador.actualizarAlumno(alumno);

        if (resultado) {

            JOptionPane.showMessageDialog(this,
                "Alumno actualizado correctamente.");

            cargarAlumnos();

        } else {

            JOptionPane.showMessageDialog(this,
                "Error al actualizar el alumno.");

        }

    }

}