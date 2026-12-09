package vista;

import java.awt.BorderLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;

import modelo.Alumno;
import modelo.Responsable;

import controlador.AlumnoControlador;
import controlador.ResponsableControlador;

public class ConsultarResponsablesVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTable tablaResponsables;
    private DefaultTableModel modeloTabla;

    private ResponsableControlador responsableControlador;
    private AlumnoControlador alumnoControlador;

    public ConsultarResponsablesVista() {

        responsableControlador = new ResponsableControlador();
        alumnoControlador = new AlumnoControlador();

        setTitle("Consultar responsables");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 900, 400);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout());
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        String[] columnas = {
                "ID Responsable",
                "ID Alumno",
                "Alumno",
                "Nombre Responsable",
                "Parentesco",
                "Teléfono",
                "Correo"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaResponsables = new JTable(modeloTabla);

        contentPane.add(
                new JScrollPane(tablaResponsables),
                BorderLayout.CENTER
        );

        cargarResponsables();
    }

    private void cargarResponsables() {

        modeloTabla.setRowCount(0);

        ArrayList<Responsable> responsables =
                responsableControlador.consultarResponsables();

        ArrayList<Alumno> alumnos =
                alumnoControlador.consultarAlumnos();

        if (responsables == null) {
            return;
        }

        for (Responsable responsable : responsables) {

            String nombreAlumno = "No encontrado";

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

            Object[] fila = {
                    responsable.getId_responsable(),
                    responsable.getId_alumno(),
                    nombreAlumno,
                    responsable.getNombre(),
                    responsable.getParentesco(),
                    responsable.getTelefono(),
                    responsable.getCorreo()
            };

            modeloTabla.addRow(fila);
        }
    }
}