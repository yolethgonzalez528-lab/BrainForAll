package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;

import modelo.Tutor;
import modelo.Materia;
import modelo.TutorMateria;

import controlador.TutorControlador;
import controlador.MateriaControlador;
import controlador.TutorMateriaControlador;

public class ConsultarTutorMateriasVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTable tablaAsignaciones;
    private DefaultTableModel modeloTabla;

    private JButton btnActualizar;
    private JButton btnCerrar;

    private TutorControlador tutorControlador;
    private MateriaControlador materiaControlador;
    private TutorMateriaControlador tutorMateriaControlador;

    public ConsultarTutorMateriasVista() {

        tutorControlador = new TutorControlador();
        materiaControlador = new MateriaControlador();
        tutorMateriaControlador = new TutorMateriaControlador();

        setTitle("Consultar materias asignadas a maestros");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 800, 400);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        String[] columnas = {
            "ID Asignación",
            "ID Maestro",
            "Nombre del maestro",
            "ID Materia",
            "Nombre de la materia"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaAsignaciones = new JTable(modeloTabla);

        JScrollPane scrollPane = new JScrollPane(tablaAsignaciones);
        contentPane.add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnActualizar = new JButton("Actualizar lista");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        btnActualizar.addActionListener(e -> cargarAsignaciones());

        btnCerrar.addActionListener(e -> dispose());

        cargarAsignaciones();
    }

    private void cargarAsignaciones() {

        modeloTabla.setRowCount(0);

        ArrayList<TutorMateria> asignaciones =
                tutorMateriaControlador.consultarTutorMaterias();

        ArrayList<Tutor> maestros =
                tutorControlador.consultarTutores();

        ArrayList<Materia> materias =
                materiaControlador.consultarMaterias();

        if (asignaciones != null && !asignaciones.isEmpty()) {

            for (TutorMateria asignacion : asignaciones) {

                String nombreMaestro = "No encontrado";
                String nombreMateria = "No encontrada";

                for (Tutor tutor : maestros) {

                    if (tutor.getId_tutor() == asignacion.getId_tutor()) {

                        nombreMaestro = tutor.getNombre() + " "
                                + tutor.getApellido_paterno() + " "
                                + tutor.getApellido_materno();

                        break;
                    }
                }

                for (Materia materia : materias) {

                    if (materia.getId_materia() == asignacion.getId_materia()) {

                        nombreMateria = materia.getNombre();

                        break;
                    }
                }

                Object[] fila = {
                    asignacion.getId_tutor_materia(),
                    asignacion.getId_tutor(),
                    nombreMaestro,
                    asignacion.getId_materia(),
                    nombreMateria
                };

                modeloTabla.addRow(fila);
            }

        } else {

            JOptionPane.showMessageDialog(this,
                    "No hay materias asignadas a maestros.");
        }
    }
}