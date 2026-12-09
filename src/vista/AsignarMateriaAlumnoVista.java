package vista;

import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Alumno;
import modelo.Materia;

import controlador.AlumnoControlador;
import controlador.MateriaControlador;
import controlador.AlumnoMateriaControlador;

public class AsignarMateriaAlumnoVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JComboBox<Alumno> comboAlumnos;
    private JComboBox<Materia> comboMaterias;

    private AlumnoControlador alumnoControlador;
    private MateriaControlador materiaControlador;
    private AlumnoMateriaControlador asignacionControlador;

    public AsignarMateriaAlumnoVista() {

        setTitle("Brain For All - Asignar materias a alumnos");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        alumnoControlador = new AlumnoControlador();
        materiaControlador = new MateriaControlador();
        asignacionControlador = new AlumnoMateriaControlador();

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(new EmptyBorder(25, 35, 25, 35));

        JLabel lblTitulo = new JLabel("ASIGNACIÓN DE MATERIAS");
        JLabel lblAlumno = new JLabel("Selecciona al alumno:");
        JLabel lblMateria = new JLabel("Selecciona la materia:");

        comboAlumnos = new JComboBox<>();
        comboMaterias = new JComboBox<>();

        JButton btnAsignar = new JButton("Asignar materia");
        JButton btnCerrar = new JButton("Cerrar");

        panel.add(lblTitulo);
        panel.add(lblAlumno);
        panel.add(comboAlumnos);
        panel.add(lblMateria);
        panel.add(comboMaterias);

        JPanel panelBotones = new JPanel();

        panelBotones.add(btnAsignar);
        panelBotones.add(btnCerrar);

        add(panel, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        cargarAlumnos();
        cargarMaterias();

        btnAsignar.addActionListener(e -> asignarMateria());
        btnCerrar.addActionListener(e -> dispose());
    }

    // CARGAR ALUMNOS
    private void cargarAlumnos() {

        ArrayList<Alumno> alumnos =
                alumnoControlador.consultarAlumnos();

        for (Alumno alumno : alumnos) {
            comboAlumnos.addItem(alumno);
        }
    }

    // CARGAR MATERIAS
    private void cargarMaterias() {

        ArrayList<Materia> materias =
                materiaControlador.consultarMaterias();

        for (Materia materia : materias) {
            comboMaterias.addItem(materia);
        }
    }

    // ASIGNAR MATERIA
    private void asignarMateria() {

        Alumno alumno =
                (Alumno) comboAlumnos.getSelectedItem();

        Materia materia =
                (Materia) comboMaterias.getSelectedItem();

        if (alumno == null || materia == null) {

            JOptionPane.showMessageDialog(
                this,
                "Debes seleccionar un alumno y una materia."
            );

            return;
        }

        int idAlumno = alumno.getId_alumno();
        int idMateria = materia.getId_materia();

        if (asignacionControlador.existeAsignacion(
                idAlumno, idMateria)) {

            JOptionPane.showMessageDialog(
                this,
                "Esta materia ya está asignada a este alumno."
            );

            return;
        }

        boolean resultado =
                asignacionControlador.asignarMateria(
                    idAlumno, idMateria
                );

        if (resultado) {

            JOptionPane.showMessageDialog(
                this,
                "Materia asignada correctamente."
            );

        } else {

            JOptionPane.showMessageDialog(
                this,
                "No se pudo asignar la materia."
            );
        }
    }
}