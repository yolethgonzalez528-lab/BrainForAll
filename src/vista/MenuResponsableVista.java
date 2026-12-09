package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import controlador.ResponsableCuentaControlador;
import modelo.Sesion;

public class MenuResponsableVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTable tablaAlumnos;
    private DefaultTableModel modeloTabla;

    private ResponsableCuentaControlador controlador =
            new ResponsableCuentaControlador();

    public MenuResponsableVista() {

        if (!"RESPONSABLE".equalsIgnoreCase(Sesion.getRolActual())) {
            JOptionPane.showMessageDialog(
                null,
                "No tienes permiso para acceder a este espacio."
            );

            dispose();
            return;
        }

        setTitle("Brain For All - Espacio del responsable");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        int idUsuario = Sesion.getIdUsuarioActual();

        String nombre = controlador.consultarNombreResponsable(idUsuario);

        if (nombre == null) {
            nombre = "Responsable";
        }

        JLabel lblTitulo = new JLabel(
            "Bienvenido/a, " + nombre,
            JLabel.CENTER
        );

        add(lblTitulo, BorderLayout.NORTH);

        String[] columnas = {
            "ID Alumno",
            "Nombre",
            "Apellido paterno",
            "Apellido materno",
            "Grupo",
            "Semestre",
            "Parentesco"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaAlumnos = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tablaAlumnos);

        add(scroll, BorderLayout.CENTER);

        JButton btnActualizar = new JButton("Actualizar");
        JButton btnCerrarSesion = new JButton("Cerrar sesión");

        JPanel panelBotones = new JPanel(new FlowLayout());

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrarSesion);

        add(panelBotones, BorderLayout.SOUTH);

        btnActualizar.addActionListener(e -> cargarAlumnos());

        btnCerrarSesion.addActionListener(e -> {

            int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas cerrar sesión?",
                "Cerrar sesión",
                JOptionPane.YES_NO_OPTION
            );

            if (opcion == JOptionPane.YES_OPTION) {

            	Sesion.cerrar();

                dispose();

                new LoginVista().setVisible(true);
            }
        });

        cargarAlumnos();
    }

    private void cargarAlumnos() {

        modeloTabla.setRowCount(0);

        int idUsuario = Sesion.getIdUsuarioActual();

        ArrayList<String[]> alumnos =
                controlador.consultarAlumnosVinculados(idUsuario);

        for (String[] alumno : alumnos) {
            modeloTabla.addRow(alumno);
        }

        if (alumnos.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Todavía no tienes alumnos vinculados a tu cuenta."
            );
        }
    }
}