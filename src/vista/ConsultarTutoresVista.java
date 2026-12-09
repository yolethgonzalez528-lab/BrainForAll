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
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;

import modelo.Tutor;
import controlador.TutorControlador;

public class ConsultarTutoresVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTable tablaTutores;
    private DefaultTableModel modeloTabla;

    private JButton btnActualizar;
    private JButton btnCerrar;

    private TutorControlador tutorControlador;

    public ConsultarTutoresVista() {

        tutorControlador = new TutorControlador();

        setTitle("Consultar tutores");
        setSize(950, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("CONSULTA DE TUTORES");
        titulo.setHorizontalAlignment(JLabel.CENTER);

        panelPrincipal.add(titulo, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(
            new Object[] {
                "ID",
                "ID Usuario",
                "Nombre",
                "Apellido paterno",
                "Apellido materno",
                "Especialidad",
                "Correo"
            }, 0
        ) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaTutores = new JTable(modeloTabla);

        JScrollPane scrollPane = new JScrollPane(tablaTutores);

        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        btnActualizar = new JButton("Actualizar tabla");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);

        btnActualizar.addActionListener(e -> cargarTutores());

        btnCerrar.addActionListener(e -> dispose());

        cargarTutores();
    }

    private void cargarTutores() {

        modeloTabla.setRowCount(0);

        ArrayList<Tutor> lista =
                tutorControlador.consultarTutores();

        for (Tutor tutor : lista) {

            modeloTabla.addRow(new Object[] {
                tutor.getId_tutor(),
                tutor.getId_usuario(),
                tutor.getNombre(),
                tutor.getApellido_paterno(),
                tutor.getApellido_materno(),
                tutor.getEspecialidad(),
                tutor.getCorreo()
            });
        }

        if (lista.isEmpty()) {

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "No hay tutores registrados."
            );
        }
    }
}