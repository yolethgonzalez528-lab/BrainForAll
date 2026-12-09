package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Alumno;
import modelo.Responsable;

import controlador.AlumnoControlador;
import controlador.ResponsableControlador;

public class ResponsableVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<Alumno> cmbAlumno;
    private JComboBox<String> cmbParentesco;

    private JTextField txtNombre;
    private JTextField txtTelefono;
    private JTextField txtCorreo;

    private JButton btnGuardar;
    private JButton btnCerrar;

    private AlumnoControlador alumnoControlador;
    private ResponsableControlador responsableControlador;

    public ResponsableVista() {

        alumnoControlador = new AlumnoControlador();
        responsableControlador = new ResponsableControlador();

        setTitle("Registrar responsable");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 500, 400);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelDatos = new JPanel(new GridLayout(5, 2, 10, 10));

        panelDatos.add(new JLabel("Seleccionar alumno:"));

        cmbAlumno = new JComboBox<>();
        panelDatos.add(cmbAlumno);

        panelDatos.add(new JLabel("Nombre del responsable:"));

        txtNombre = new JTextField();
        panelDatos.add(txtNombre);

        panelDatos.add(new JLabel("Parentesco:"));

        cmbParentesco = new JComboBox<>(new String[] {
                "Madre",
                "Padre",
                "Tutor legal",
                "Abuelo/a",
                "Otro"
        });

        panelDatos.add(cmbParentesco);

        panelDatos.add(new JLabel("Teléfono:"));

        txtTelefono = new JTextField();
        panelDatos.add(txtTelefono);

        panelDatos.add(new JLabel("Correo:"));

        txtCorreo = new JTextField();
        panelDatos.add(txtCorreo);

        contentPane.add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        btnGuardar = new JButton("Guardar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardarResponsable());

        btnCerrar.addActionListener(e -> dispose());

        cargarAlumnos();
    }

    private void cargarAlumnos() {

        cmbAlumno.removeAllItems();

        ArrayList<Alumno> lista = alumnoControlador.consultarAlumnos();

        if (lista != null) {
            for (Alumno alumno : lista) {
                cmbAlumno.addItem(alumno);
            }
        }

        btnGuardar.setEnabled(cmbAlumno.getItemCount() > 0);

        if (cmbAlumno.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Primero debes registrar un alumno.");
        }
    }

    private void guardarResponsable() {

        Alumno alumno = (Alumno) cmbAlumno.getSelectedItem();

        String nombre = txtNombre.getText().trim();
        String parentesco = (String) cmbParentesco.getSelectedItem();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

        if (alumno == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un alumno.");
            return;
        }

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa el nombre del responsable.");
            return;
        }

        if (nombre.length() > 150) {
            JOptionPane.showMessageDialog(this,
                    "El nombre no puede superar 150 caracteres.");
            return;
        }

        if (telefono.length() > 20) {
            JOptionPane.showMessageDialog(this,
                    "El teléfono no puede superar 20 caracteres.");
            return;
        }

        if (correo.length() > 254) {
            JOptionPane.showMessageDialog(this,
                    "El correo no puede superar 254 caracteres.");
            return;
        }

        if (!correo.isEmpty() && !modelo.Validaciones.validarCorreo(correo)) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa un correo válido.");
            return;
        }

        if (responsableControlador.existeResponsable(
                alumno.getId_alumno())) {

            JOptionPane.showMessageDialog(this,
                    "Este alumno ya tiene un responsable registrado.");
            return;
        }

        Responsable responsable = new Responsable(
                0,
                alumno.getId_alumno(),
                nombre,
                parentesco,
                telefono.isEmpty() ? null : telefono,
                correo.isEmpty() ? null : correo
        );

        boolean guardado =
                responsableControlador.guardarResponsable(responsable);

        if (guardado) {

            JOptionPane.showMessageDialog(this,
                    "Responsable registrado correctamente.");

            txtNombre.setText("");
            txtTelefono.setText("");
            txtCorreo.setText("");
            cmbParentesco.setSelectedIndex(0);

        } else {

            JOptionPane.showMessageDialog(this,
                    "No fue posible registrar al responsable.");
        }
    }
}