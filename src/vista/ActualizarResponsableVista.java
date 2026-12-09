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

public class ActualizarResponsableVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<Responsable> cmbResponsable;
    private JComboBox<Alumno> cmbAlumno;
    private JComboBox<String> cmbParentesco;

    private JTextField txtNombre;
    private JTextField txtTelefono;
    private JTextField txtCorreo;

    private JButton btnActualizar;
    private JButton btnCerrar;

    private ResponsableControlador responsableControlador;
    private AlumnoControlador alumnoControlador;

    public ActualizarResponsableVista() {

        responsableControlador = new ResponsableControlador();
        alumnoControlador = new AlumnoControlador();

        setTitle("Actualizar responsable");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 550, 450);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelDatos = new JPanel(new GridLayout(6, 2, 10, 10));

        panelDatos.add(new JLabel("Seleccionar responsable:"));

        cmbResponsable = new JComboBox<>();
        panelDatos.add(cmbResponsable);

        panelDatos.add(new JLabel("Alumno:"));

        cmbAlumno = new JComboBox<>();
        panelDatos.add(cmbAlumno);

        panelDatos.add(new JLabel("Nombre:"));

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

        btnActualizar = new JButton("Actualizar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        cmbResponsable.addActionListener(e -> cargarDatosResponsable());

        btnActualizar.addActionListener(e -> actualizarResponsable());

        btnCerrar.addActionListener(e -> dispose());

        cargarAlumnos();
        cargarResponsables();
    }

    private void cargarAlumnos() {

        cmbAlumno.removeAllItems();

        ArrayList<Alumno> lista = alumnoControlador.consultarAlumnos();

        if (lista != null) {
            for (Alumno alumno : lista) {
                cmbAlumno.addItem(alumno);
            }
        }
    }

    private void cargarResponsables() {

        cmbResponsable.removeAllItems();

        ArrayList<Responsable> lista =
                responsableControlador.consultarResponsables();

        if (lista != null) {
            for (Responsable responsable : lista) {
                cmbResponsable.addItem(responsable);
            }
        }

        boolean hayResponsables = cmbResponsable.getItemCount() > 0;

        btnActualizar.setEnabled(hayResponsables);

        if (hayResponsables) {
            cargarDatosResponsable();
        } else {
            limpiarCampos();

            JOptionPane.showMessageDialog(this,
                    "No hay responsables registrados.");
        }
    }

    private void cargarDatosResponsable() {

        Responsable responsable =
                (Responsable) cmbResponsable.getSelectedItem();

        if (responsable == null) {
            return;
        }

        for (int i = 0; i < cmbAlumno.getItemCount(); i++) {

            Alumno alumno = cmbAlumno.getItemAt(i);

            if (alumno.getId_alumno() == responsable.getId_alumno()) {
                cmbAlumno.setSelectedIndex(i);
                break;
            }
        }

        txtNombre.setText(responsable.getNombre());

        cmbParentesco.setSelectedItem(responsable.getParentesco());

        txtTelefono.setText(
                responsable.getTelefono() == null
                        ? ""
                        : responsable.getTelefono()
        );

        txtCorreo.setText(
                responsable.getCorreo() == null
                        ? ""
                        : responsable.getCorreo()
        );
    }

    private void limpiarCampos() {

        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        cmbParentesco.setSelectedIndex(0);
    }

    private void actualizarResponsable() {

        Responsable responsable =
                (Responsable) cmbResponsable.getSelectedItem();

        Alumno alumno = (Alumno) cmbAlumno.getSelectedItem();

        if (responsable == null || alumno == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un responsable y un alumno.");
            return;
        }

        String nombre = txtNombre.getText().trim();
        String parentesco = (String) cmbParentesco.getSelectedItem();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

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

        if (!correo.isEmpty()
                && !modelo.Validaciones.validarCorreo(correo)) {

            JOptionPane.showMessageDialog(this,
                    "Ingresa un correo válido.");
            return;
        }

        responsable.setId_alumno(alumno.getId_alumno());
        responsable.setNombre(nombre);
        responsable.setParentesco(parentesco);
        responsable.setTelefono(telefono.isEmpty() ? null : telefono);
        responsable.setCorreo(correo.isEmpty() ? null : correo);

        boolean actualizado =
                responsableControlador.actualizarResponsable(responsable);

        if (actualizado) {

            JOptionPane.showMessageDialog(this,
                    "Responsable actualizado correctamente.");

            cargarResponsables();

        } else {

            JOptionPane.showMessageDialog(this,
                    "No fue posible actualizar al responsable.");
        }
    }
}