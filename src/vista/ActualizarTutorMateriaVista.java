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

public class ActualizarTutorMateriaVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<TutorMateria> cmbAsignacion;
    private JComboBox<Tutor> cmbTutor;
    private JComboBox<Materia> cmbMateria;

    private JButton btnActualizar;
    private JButton btnCerrar;

    private TutorControlador tutorControlador;
    private MateriaControlador materiaControlador;
    private TutorMateriaControlador tutorMateriaControlador;

    public ActualizarTutorMateriaVista() {

        tutorControlador = new TutorControlador();
        materiaControlador = new MateriaControlador();
        tutorMateriaControlador = new TutorMateriaControlador();

        setTitle("Actualizar asignación de materia");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 550, 300);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelDatos = new JPanel(new GridLayout(3, 2, 10, 10));

        panelDatos.add(new JLabel("Seleccionar asignación:"));

        cmbAsignacion = new JComboBox<>();
        panelDatos.add(cmbAsignacion);

        panelDatos.add(new JLabel("Seleccionar maestro:"));

        cmbTutor = new JComboBox<>();
        panelDatos.add(cmbTutor);

        panelDatos.add(new JLabel("Seleccionar materia:"));

        cmbMateria = new JComboBox<>();
        panelDatos.add(cmbMateria);

        contentPane.add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnActualizar = new JButton("Actualizar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        cmbAsignacion.addActionListener(e -> cargarDatosAsignacion());

        btnActualizar.addActionListener(e -> actualizarAsignacion());

        btnCerrar.addActionListener(e -> dispose());

        cargarMaestros();
        cargarMaterias();
        cargarAsignaciones();

        btnActualizar.setEnabled(
                cmbAsignacion.getItemCount() > 0 &&
                cmbTutor.getItemCount() > 0 &&
                cmbMateria.getItemCount() > 0
        );
    }

    private void cargarMaestros() {

        cmbTutor.removeAllItems();

        ArrayList<Tutor> lista = tutorControlador.consultarTutores();

        if (lista != null) {
            for (Tutor tutor : lista) {
                cmbTutor.addItem(tutor);
            }
        }
    }

    private void cargarMaterias() {

        cmbMateria.removeAllItems();

        ArrayList<Materia> lista = materiaControlador.consultarMaterias();

        if (lista != null) {
            for (Materia materia : lista) {
                cmbMateria.addItem(materia);
            }
        }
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

        if (cmbAsignacion.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "No hay asignaciones registradas.");
        } else {
            cargarDatosAsignacion();
        }
    }

    private void cargarDatosAsignacion() {

        TutorMateria asignacion =
                (TutorMateria) cmbAsignacion.getSelectedItem();

        if (asignacion == null) {
            return;
        }

        for (int i = 0; i < cmbTutor.getItemCount(); i++) {

            if (cmbTutor.getItemAt(i).getId_tutor()
                    == asignacion.getId_tutor()) {

                cmbTutor.setSelectedIndex(i);
                break;
            }
        }

        for (int i = 0; i < cmbMateria.getItemCount(); i++) {

            if (cmbMateria.getItemAt(i).getId_materia()
                    == asignacion.getId_materia()) {

                cmbMateria.setSelectedIndex(i);
                break;
            }
        }
    }

    private void actualizarAsignacion() {

        TutorMateria asignacion =
                (TutorMateria) cmbAsignacion.getSelectedItem();

        Tutor tutor = (Tutor) cmbTutor.getSelectedItem();

        Materia materia = (Materia) cmbMateria.getSelectedItem();

        if (asignacion == null || tutor == null || materia == null) {

            JOptionPane.showMessageDialog(this,
                    "Selecciona una asignación, un maestro y una materia.");
            return;
        }

        boolean existe = tutorMateriaControlador.existeOtraAsignacion(
                tutor.getId_tutor(),
                materia.getId_materia(),
                asignacion.getId_tutor_materia()
        );

        if (existe) {

            JOptionPane.showMessageDialog(this,
                    "Este maestro ya tiene asignada esta materia.");
            return;
        }

        asignacion.setId_tutor(tutor.getId_tutor());
        asignacion.setId_materia(materia.getId_materia());

        boolean actualizado =
                tutorMateriaControlador.actualizarTutorMateria(asignacion);

        if (actualizado) {

            JOptionPane.showMessageDialog(this,
                    "Asignación actualizada correctamente.");

            cargarAsignaciones();

        } else {

            JOptionPane.showMessageDialog(this,
                    "No fue posible actualizar la asignación.");
        }
    }
}