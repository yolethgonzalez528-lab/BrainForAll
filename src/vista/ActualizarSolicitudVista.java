package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.text.SimpleDateFormat;

import javax.swing.*;

import modelo.SolicitudAsesoria;
import controlador.SolicitudAsesoriaControlador;

public class ActualizarSolicitudVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtIdSolicitud;
    private JTextField txtIdAlumno;
    private JTextField txtIdTutorMateria;
    private JTextField txtFecha;

    private JComboBox<String> cmbEstado;

    private SolicitudAsesoriaControlador controlador;

    public ActualizarSolicitudVista() {

        controlador = new SolicitudAsesoriaControlador();

        setTitle("Actualizar solicitud de asesoría");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        panel.add(new JLabel("ID de solicitud:"));
        txtIdSolicitud = new JTextField();
        panel.add(txtIdSolicitud);

        panel.add(new JLabel("ID del alumno:"));
        txtIdAlumno = new JTextField();
        txtIdAlumno.setEnabled(false);
        panel.add(txtIdAlumno);

        panel.add(new JLabel("ID tutor-materia:"));
        txtIdTutorMateria = new JTextField();
        txtIdTutorMateria.setEnabled(false);
        panel.add(txtIdTutorMateria);

        panel.add(new JLabel("Fecha (dd/MM/yyyy HH:mm):"));
        txtFecha = new JTextField();
        txtFecha.setEnabled(false);
        panel.add(txtFecha);

        panel.add(new JLabel("Estado:"));
        cmbEstado = new JComboBox<>(
                new String[]{"Pendiente", "Aceptada", "Rechazada", "Finalizada"}
        );
        cmbEstado.setEnabled(false);
        panel.add(cmbEstado);

        JButton btnBuscar = new JButton("Buscar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnLimpiar = new JButton("Limpiar");

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnBuscar);
        botones.add(btnActualizar);
        botones.add(btnLimpiar);

        add(panel, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> buscar());
        btnActualizar.addActionListener(e -> actualizar());
        btnLimpiar.addActionListener(e -> limpiar());
    }

    private void buscar() {

        try {
            int id = Integer.parseInt(txtIdSolicitud.getText().trim());

            SolicitudAsesoria solicitud =
                    controlador.buscarSolicitud(id);

            if (solicitud == null) {
                JOptionPane.showMessageDialog(this,
                        "No se encontró la solicitud.");
                return;
            }

            txtIdAlumno.setText(String.valueOf(solicitud.getIdAlumno()));
            txtIdTutorMateria.setText(
                    String.valueOf(solicitud.getIdTutorMateria()));

            SimpleDateFormat formato =
                    new SimpleDateFormat("dd/MM/yyyy HH:mm");

            txtFecha.setText(
                    formato.format(solicitud.getFechaSolicitud()));

            cmbEstado.setSelectedItem(solicitud.getEstado());

            cmbEstado.setEnabled(true);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa un ID de solicitud válido.");
        }
    }

    private void actualizar() {

        try {
            int id = Integer.parseInt(txtIdSolicitud.getText().trim());

            SolicitudAsesoria solicitud =
                    controlador.buscarSolicitud(id);

            if (solicitud == null) {
                JOptionPane.showMessageDialog(this,
                        "Primero debes buscar una solicitud existente.");
                return;
            }

            solicitud.setEstado(cmbEstado.getSelectedItem().toString());

            if (controlador.actualizarSolicitud(solicitud)) {
                JOptionPane.showMessageDialog(this,
                        "Solicitud actualizada correctamente.");
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se pudo actualizar la solicitud.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa un ID válido.");
        }
    }

    private void limpiar() {
        txtIdSolicitud.setText("");
        txtIdAlumno.setText("");
        txtIdTutorMateria.setText("");
        txtFecha.setText("");
        cmbEstado.setSelectedIndex(0);
        cmbEstado.setEnabled(false);
    }
}