package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import controlador.TutorAprobacionControlador;

public class TutorAprobacionVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTable tablaTutores;
    private DefaultTableModel modelo;

    private TutorAprobacionControlador controlador;

    public TutorAprobacionVista() {

        controlador = new TutorAprobacionControlador();

        setTitle("Brain For All - Aprobación de tutores");
        setSize(900, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel contenido = new JPanel(new BorderLayout(10, 10));

        JLabel titulo = new JLabel(
                "SOLICITUDES DE REGISTRO DE TUTORES",
                JLabel.CENTER
        );

        contenido.add(titulo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(
                new String[]{
                    "ID Tutor",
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

        tablaTutores = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tablaTutores);

        contenido.add(scroll, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnAprobar = new JButton("Aprobar tutor");
        JButton btnRechazar = new JButton("Rechazar tutor");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnAprobar);
        panelBotones.add(btnRechazar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        contenido.add(panelBotones, BorderLayout.SOUTH);

        add(contenido);

        btnAprobar.addActionListener(e -> aprobarTutor());

        btnRechazar.addActionListener(e -> rechazarTutor());

        btnActualizar.addActionListener(e -> cargarTutores());

        btnCerrar.addActionListener(e -> dispose());

        cargarTutores();
    }

    // CARGAR TUTORES PENDIENTES
    private void cargarTutores() {

        modelo.setRowCount(0);

        ArrayList<String[]> tutores =
                controlador.consultarTutoresPendientes();

        for (String[] tutor : tutores) {
            modelo.addRow(tutor);
        }

        if (tutores.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No hay solicitudes de tutores pendientes."
            );
        }
    }

    // APROBAR TUTOR
    private void aprobarTutor() {

        int fila = tablaTutores.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un tutor de la tabla."
            );

            return;
        }

        int idTutor = Integer.parseInt(
                modelo.getValueAt(fila, 0).toString()
        );

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas aprobar esta solicitud?",
                "Confirmar aprobación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        if (controlador.aprobarTutor(idTutor)) {

            JOptionPane.showMessageDialog(
                    this,
                    "El tutor fue aprobado correctamente."
            );

            cargarTutores();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo aprobar al tutor."
            );
        }
    }

    // RECHAZAR TUTOR
    private void rechazarTutor() {

        int fila = tablaTutores.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un tutor de la tabla."
            );

            return;
        }

        int idTutor = Integer.parseInt(
                modelo.getValueAt(fila, 0).toString()
        );

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas rechazar esta solicitud?",
                "Confirmar rechazo",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        if (controlador.rechazarTutor(idTutor)) {

            JOptionPane.showMessageDialog(
                    this,
                    "La solicitud fue rechazada."
            );

            cargarTutores();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo rechazar la solicitud."
            );
        }
    }
}