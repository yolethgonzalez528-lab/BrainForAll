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

public class TutorMateriaVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<Tutor> cmbTutor;
    private JComboBox<Materia> cmbMateria;

    private JButton btnGuardar;
    private JButton btnCerrar;

    private TutorControlador tutorControlador;
    private MateriaControlador materiaControlador;
    private TutorMateriaControlador tutorMateriaControlador;

    public TutorMateriaVista() {

        tutorControlador = new TutorControlador();
        materiaControlador = new MateriaControlador();
        tutorMateriaControlador = new TutorMateriaControlador();

        setTitle("Asignar materia a maestro");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 500, 250);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelDatos = new JPanel(new GridLayout(2, 2, 10, 10));

        panelDatos.add(new JLabel("Seleccionar maestro:"));

        cmbTutor = new JComboBox<>();
        panelDatos.add(cmbTutor);

        panelDatos.add(new JLabel("Seleccionar materia:"));

        cmbMateria = new JComboBox<>();
        panelDatos.add(cmbMateria);

        contentPane.add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnGuardar = new JButton("Asignar materia");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardarAsignacion());

        btnCerrar.addActionListener(e -> dispose());

        cargarMaestros();
        cargarMaterias();

        btnGuardar.setEnabled(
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

    private void guardarAsignacion() {

        Tutor tutor = (Tutor) cmbTutor.getSelectedItem();
        Materia materia = (Materia) cmbMateria.getSelectedItem();

        if (tutor == null || materia == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un maestro y una materia.");
            return;
        }

        boolean existe = tutorMateriaControlador.existeAsignacion(
                tutor.getId_tutor(),
                materia.getId_materia()
        );

        if (existe) {
            JOptionPane.showMessageDialog(this,
                    "Este maestro ya tiene asignada esta materia.");
            return;
        }

        TutorMateria tutorMateria = new TutorMateria();

        tutorMateria.setId_tutor(tutor.getId_tutor());
        tutorMateria.setId_materia(materia.getId_materia());

        boolean guardado = tutorMateriaControlador.guardarTutorMateria(
                tutorMateria
        );

        if (guardado) {

            JOptionPane.showMessageDialog(this,
                    "Materia asignada al maestro correctamente.");

        } else {

            JOptionPane.showMessageDialog(this,
                    "No fue posible realizar la asignación.");
        }
    }
}