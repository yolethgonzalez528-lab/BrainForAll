package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Alumno;
import modelo.Responsable;

import controlador.AlumnoControlador;
import controlador.ResponsableControlador;

public class EliminarResponsableVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<Responsable> cmbResponsable;

    private JLabel lblId;
    private JLabel lblAlumno;
    private JLabel lblNombre;
    private JLabel lblParentesco;
    private JLabel lblTelefono;
    private JLabel lblCorreo;

    private JButton btnEliminar;
    private JButton btnCerrar;

    private ResponsableControlador responsableControlador;
    private AlumnoControlador alumnoControlador;

    public EliminarResponsableVista() {

        responsableControlador = new ResponsableControlador();
        alumnoControlador = new AlumnoControlador();

        setTitle("Eliminar responsable");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 550, 400);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelDatos = new JPanel(new GridLayout(7, 2, 10, 10));

        panelDatos.add(new JLabel("Seleccionar responsable:"));

        cmbResponsable = new JComboBox<>();
        panelDatos.add(cmbResponsable);

        panelDatos.add(new JLabel("ID responsable:"));

        lblId = new JLabel("-");
        panelDatos.add(lblId);

        panelDatos.add(new JLabel("Alumno:"));

        lblAlumno = new JLabel("-");
        panelDatos.add(lblAlumno);

        panelDatos.add(new JLabel("Nombre:"));

        lblNombre = new JLabel("-");
        panelDatos.add(lblNombre);

        panelDatos.add(new JLabel("Parentesco:"));

        lblParentesco = new JLabel("-");
        panelDatos.add(lblParentesco);

        panelDatos.add(new JLabel("Teléfono:"));

        lblTelefono = new JLabel("-");
        panelDatos.add(lblTelefono);

        panelDatos.add(new JLabel("Correo:"));

        lblCorreo = new JLabel("-");
        panelDatos.add(lblCorreo);

        contentPane.add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        btnEliminar = new JButton("Eliminar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        cmbResponsable.addActionListener(e -> mostrarDatosResponsable());

        btnEliminar.addActionListener(e -> eliminarResponsable());

        btnCerrar.addActionListener(e -> dispose());

        cargarResponsables();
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

        btnEliminar.setEnabled(hayResponsables);

        if (hayResponsables) {
            mostrarDatosResponsable();
        } else {
            limpiarDatos();

            JOptionPane.showMessageDialog(this,
                    "No hay responsables registrados.");
        }
    }

    private void mostrarDatosResponsable() {

        Responsable responsable =
                (Responsable) cmbResponsable.getSelectedItem();

        if (responsable == null) {
            limpiarDatos();
            return;
        }

        lblId.setText(String.valueOf(
                responsable.getId_responsable()));

        lblNombre.setText(responsable.getNombre());
        lblParentesco.setText(responsable.getParentesco());

        lblTelefono.setText(
                responsable.getTelefono() == null
                        ? "-"
                        : responsable.getTelefono());

        lblCorreo.setText(
                responsable.getCorreo() == null
                        ? "-"
                        : responsable.getCorreo());

        String nombreAlumno = "No encontrado";

        ArrayList<Alumno> alumnos =
                alumnoControlador.consultarAlumnos();

        if (alumnos != null) {
            for (Alumno alumno : alumnos) {

                if (alumno.getId_alumno()
                        == responsable.getId_alumno()) {

                    nombreAlumno = alumno.getNombre() + " "
                            + alumno.getApellido_paterno() + " "
                            + alumno.getApellido_materno();

                    break;
                }
            }
        }

        lblAlumno.setText(nombreAlumno);
    }

    private void limpiarDatos() {

        lblId.setText("-");
        lblAlumno.setText("-");
        lblNombre.setText("-");
        lblParentesco.setText("-");
        lblTelefono.setText("-");
        lblCorreo.setText("-");
    }

    private void eliminarResponsable() {

        Responsable responsable =
                (Responsable) cmbResponsable.getSelectedItem();

        if (responsable == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un responsable.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de eliminar este responsable?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta == JOptionPane.YES_OPTION) {

            boolean eliminado =
                    responsableControlador.eliminarResponsable(
                            responsable.getId_responsable());

            if (eliminado) {

                JOptionPane.showMessageDialog(this,
                        "Responsable eliminado correctamente.");

                cargarResponsables();

            } else {

                JOptionPane.showMessageDialog(this,
                        "No fue posible eliminar al responsable.");
            }
        }
    }
}