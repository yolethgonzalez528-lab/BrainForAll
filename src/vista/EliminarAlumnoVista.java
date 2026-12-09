package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Alumno;
import controlador.AlumnoControlador;

public class EliminarAlumnoVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JComboBox<Alumno> cmbAlumno;

    private JLabel lblId;
    private JLabel lblNombre;
    private JLabel lblGrupo;
    private JLabel lblSemestre;

    private JButton btnEliminar;
    private JButton btnCerrar;

    private AlumnoControlador alumnoControlador;
    private boolean cargando = false;

    public EliminarAlumnoVista() {

        alumnoControlador = new AlumnoControlador();

        setTitle("Eliminar alumno");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("ELIMINAR ALUMNO");
        titulo.setHorizontalAlignment(JLabel.CENTER);

        panelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel panelDatos = new JPanel(new GridLayout(5, 2, 10, 15));

        panelDatos.add(new JLabel("Seleccionar alumno:"));

        cmbAlumno = new JComboBox<>();
        panelDatos.add(cmbAlumno);

        panelDatos.add(new JLabel("ID:"));
        lblId = new JLabel("-");
        panelDatos.add(lblId);

        panelDatos.add(new JLabel("Nombre completo:"));
        lblNombre = new JLabel("-");
        panelDatos.add(lblNombre);

        panelDatos.add(new JLabel("Grupo:"));
        lblGrupo = new JLabel("-");
        panelDatos.add(lblGrupo);

        panelDatos.add(new JLabel("Semestre:"));
        lblSemestre = new JLabel("-");
        panelDatos.add(lblSemestre);

        panelPrincipal.add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        btnEliminar = new JButton("Eliminar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);

        cmbAlumno.addActionListener(e -> {
            if (!cargando) {
                cargarDatosAlumno();
            }
        });

        btnEliminar.addActionListener(e -> eliminarAlumno());

        btnCerrar.addActionListener(e -> dispose());

        cargarAlumnos();
    }

    private void cargarAlumnos() {

        cargando = true;

        cmbAlumno.removeAllItems();

        ArrayList<Alumno> lista = alumnoControlador.consultarAlumnos();

        for (Alumno alumno : lista) {
            cmbAlumno.addItem(alumno);
        }

        cargando = false;

        if (cmbAlumno.getItemCount() > 0) {
            btnEliminar.setEnabled(true);
            cargarDatosAlumno();
        } else {
            btnEliminar.setEnabled(false);
            limpiarDatos();

            JOptionPane.showMessageDialog(
                this,
                "No hay alumnos registrados."
            );
        }
    }

    private void cargarDatosAlumno() {

        Alumno alumno = (Alumno) cmbAlumno.getSelectedItem();

        if (alumno != null) {

            lblId.setText(String.valueOf(alumno.getId_alumno()));

            lblNombre.setText(
                alumno.getNombre() + " "
                + alumno.getApellido_paterno() + " "
                + alumno.getApellido_materno()
            );

            lblGrupo.setText(alumno.getGrupo());

            lblSemestre.setText(
                String.valueOf(alumno.getSemestre())
            );

        } else {
            limpiarDatos();
        }
    }

    private void limpiarDatos() {

        lblId.setText("-");
        lblNombre.setText("-");
        lblGrupo.setText("-");
        lblSemestre.setText("-");
    }

    private void eliminarAlumno() {

        Alumno alumno = (Alumno) cmbAlumno.getSelectedItem();

        if (alumno == null) {
            JOptionPane.showMessageDialog(
                this,
                "Selecciona un alumno."
            );
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
            this,
            "¿Estás seguro de eliminar al alumno "
            + alumno.getNombre() + " "
            + alumno.getApellido_paterno() + "?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (respuesta == JOptionPane.YES_OPTION) {

            boolean eliminado = alumnoControlador.eliminarAlumno(
                alumno.getId_alumno()
            );

            if (eliminado) {

                JOptionPane.showMessageDialog(
                    this,
                    "Alumno eliminado correctamente."
                );

                cargarAlumnos();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "No fue posible eliminar al alumno."
                );
            }
        }
    }
}