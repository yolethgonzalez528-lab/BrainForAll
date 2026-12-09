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

import modelo.Tutor;
import modelo.Materia;
import modelo.TutorMateria;

import controlador.TutorControlador;
import controlador.MateriaControlador;
import controlador.TutorMateriaControlador;

public class EliminarTutorMateriaVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<TutorMateria> cmbAsignacion;

    private JLabel lblId;
    private JLabel lblMaestro;
    private JLabel lblMateria;

    private JButton btnEliminar;
    private JButton btnCerrar;

    private TutorControlador tutorControlador;
    private MateriaControlador materiaControlador;
    private TutorMateriaControlador tutorMateriaControlador;

    public EliminarTutorMateriaVista() {

        tutorControlador = new TutorControlador();
        materiaControlador = new MateriaControlador();
        tutorMateriaControlador = new TutorMateriaControlador();

        setTitle("Eliminar asignación de materia");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 550, 300);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelDatos = new JPanel(new GridLayout(4, 2, 10, 10));

        panelDatos.add(new JLabel("Seleccionar asignación:"));

        cmbAsignacion = new JComboBox<>();
        panelDatos.add(cmbAsignacion);

        panelDatos.add(new JLabel("ID asignación:"));

        lblId = new JLabel("-");
        panelDatos.add(lblId);

        panelDatos.add(new JLabel("Maestro:"));

        lblMaestro = new JLabel("-");
        panelDatos.add(lblMaestro);

        panelDatos.add(new JLabel("Materia:"));

        lblMateria = new JLabel("-");
        panelDatos.add(lblMateria);

        contentPane.add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnEliminar = new JButton("Eliminar asignación");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        cmbAsignacion.addActionListener(e -> mostrarDatosAsignacion());

        btnEliminar.addActionListener(e -> eliminarAsignacion());

        btnCerrar.addActionListener(e -> dispose());

        cargarAsignaciones();
    }

    private void cargarAsignaciones() {

        cmbAsignacion.removeAllItems();

        ArrayList<TutorMateria> lista =
                tutorMateriaControlador.consultarTutorMaterias();

        if (lista != null) {
            for (TutorMateria asignacion : lista) {
                cmbAsignacion.addItem(asignacion);
            }
        }

        boolean hayAsignaciones = cmbAsignacion.getItemCount() > 0;

        btnEliminar.setEnabled(hayAsignaciones);

        if (hayAsignaciones) {
            mostrarDatosAsignacion();
        } else {
            limpiarDatos();

            JOptionPane.showMessageDialog(this,
                    "No hay asignaciones registradas.");
        }
    }

    private void mostrarDatosAsignacion() {

        TutorMateria asignacion =
                (TutorMateria) cmbAsignacion.getSelectedItem();

        if (asignacion == null) {
            limpiarDatos();
            return;
        }

        lblId.setText(String.valueOf(
                asignacion.getId_tutor_materia()));

        String nombreMaestro = "No encontrado";
        String nombreMateria = "No encontrada";

        ArrayList<Tutor> maestros = tutorControlador.consultarTutores();

        if (maestros != null) {
            for (Tutor tutor : maestros) {

                if (tutor.getId_tutor() == asignacion.getId_tutor()) {

                    nombreMaestro = tutor.getNombre() + " "
                            + tutor.getApellido_paterno() + " "
                            + tutor.getApellido_materno();

                    break;
                }
            }
        }

        ArrayList<Materia> materias = materiaControlador.consultarMaterias();

        if (materias != null) {
            for (Materia materia : materias) {

                if (materia.getId_materia() == asignacion.getId_materia()) {

                    nombreMateria = materia.getNombre();

                    break;
                }
            }
        }

        lblMaestro.setText(nombreMaestro);
        lblMateria.setText(nombreMateria);
    }

    private void limpiarDatos() {

        lblId.setText("-");
        lblMaestro.setText("-");
        lblMateria.setText("-");
    }

    private void eliminarAsignacion() {

        TutorMateria asignacion =
                (TutorMateria) cmbAsignacion.getSelectedItem();

        if (asignacion == null) {

            JOptionPane.showMessageDialog(this,
                    "Selecciona una asignación.");

            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Estás seguro de eliminar esta asignación?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {

            boolean eliminado =
                    tutorMateriaControlador.eliminarTutorMateria(
                            asignacion.getId_tutor_materia());

            if (eliminado) {

                JOptionPane.showMessageDialog(this,
                        "Asignación eliminada correctamente.");

                cargarAsignaciones();

            } else {

                JOptionPane.showMessageDialog(this,
                        "No fue posible eliminar la asignación.");
            }
        }
    }
}