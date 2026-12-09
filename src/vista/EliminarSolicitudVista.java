package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.text.SimpleDateFormat;

import javax.swing.*;

import modelo.SolicitudAsesoria;
import controlador.SolicitudAsesoriaControlador;

public class EliminarSolicitudVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtIdSolicitud;
    private JTextField txtIdAlumno;
    private JTextField txtIdTutorMateria;
    private JTextField txtFecha;
    private JTextField txtEstado;

    private SolicitudAsesoriaControlador controlador;

    public EliminarSolicitudVista() {

        controlador = new SolicitudAsesoriaControlador();

        setTitle("Eliminar solicitud de asesoría");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        panel.add(new JLabel("ID de solicitud:"));
        txtIdSolicitud = new JTextField();
        panel.add(txtIdSolicitud);

        panel.add(new JLabel("ID del alumno:"));
        txtIdAlumno = new JTextField();
        txtIdAlumno.setEditable(false);
        panel.add(txtIdAlumno);

        panel.add(new JLabel("ID tutor-materia:"));
        txtIdTutorMateria = new JTextField();
        txtIdTutorMateria.setEditable(false);
        panel.add(txtIdTutorMateria);

        panel.add(new JLabel("Fecha de solicitud:"));
        txtFecha = new JTextField();
        txtFecha.setEditable(false);
        panel.add(txtFecha);

        panel.add(new JLabel("Estado:"));
        txtEstado = new JTextField();
        txtEstado.setEditable(false);
        panel.add(txtEstado);

        JButton btnBuscar = new JButton("Buscar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnBuscar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        add(panel, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> buscar());
        btnEliminar.addActionListener(e -> eliminar());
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
                    new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

            txtFecha.setText(
                    formato.format(solicitud.getFechaSolicitud()));

            txtEstado.setText(solicitud.getEstado());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa un ID de solicitud válido.");
        }
    }

    private void eliminar() {

        try {
            int id = Integer.parseInt(txtIdSolicitud.getText().trim());

            SolicitudAsesoria solicitud =
                    controlador.buscarSolicitud(id);

            if (solicitud == null) {
                JOptionPane.showMessageDialog(this,
                        "Primero debes buscar una solicitud existente.");
                return;
            }

            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Estás seguro de eliminar esta solicitud?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == JOptionPane.YES_OPTION) {

                if (controlador.eliminarSolicitud(id)) {
                    JOptionPane.showMessageDialog(this,
                            "Solicitud eliminada correctamente.");
                    limpiar();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "No se pudo eliminar la solicitud.");
                }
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
        txtEstado.setText("");
    }
}