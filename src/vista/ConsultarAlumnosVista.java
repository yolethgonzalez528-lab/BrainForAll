package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import modelo.Alumno;
import controlador.AlumnoControlador;

public class ConsultarAlumnosVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JTable tablaAlumnos;
    private DefaultTableModel modeloTabla;

    private JButton btnActualizar;
    private JButton btnCerrar;

    private AlumnoControlador controlador;

    public ConsultarAlumnosVista() {

        controlador = new AlumnoControlador();

        setTitle("Brain for All - Consulta de alumnos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(950, 400);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        // TABLA
        String[] columnas = {
            "ID",
            "ID Usuario",
            "Nombre",
            "Apellido paterno",
            "Apellido materno",
            "Grupo",
            "Semestre"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaAlumnos = new JTable(modeloTabla);

        JScrollPane scrollPane = new JScrollPane(tablaAlumnos);

        contentPane.add(scrollPane, BorderLayout.CENTER);

        // BOTONES
        JPanel panelBotones = new JPanel(new FlowLayout());

        btnActualizar = new JButton("Actualizar tabla");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        // EVENTOS
        btnActualizar.addActionListener(e -> cargarAlumnos());

        btnCerrar.addActionListener(e -> dispose());

        // CARGAR DATOS
        cargarAlumnos();

    }

    // CONSULTAR Y MOSTRAR ALUMNOS
    private void cargarAlumnos() {

        modeloTabla.setRowCount(0);

        ArrayList<Alumno> lista = controlador.consultarAlumnos();

        for (Alumno alumno : lista) {

            Object[] fila = {

                alumno.getId_alumno(),
                alumno.getId_usuario(),
                alumno.getNombre(),
                alumno.getApellido_paterno(),
                alumno.getApellido_materno(),
                alumno.getGrupo(),
                alumno.getSemestre()

            };

            modeloTabla.addRow(fila);

        }

        if (lista.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "No hay alumnos registrados.");

        }

    }

}