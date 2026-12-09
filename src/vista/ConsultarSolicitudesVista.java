package vista;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import modelo.SolicitudAsesoria;
import controlador.SolicitudAsesoriaControlador;

public class ConsultarSolicitudesVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTable tabla;
    private DefaultTableModel modelo;
    private SolicitudAsesoriaControlador controlador;

    public ConsultarSolicitudesVista() {

        controlador = new SolicitudAsesoriaControlador();

        setTitle("Consultar solicitudes de asesoría");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        modelo = new DefaultTableModel(
                new String[]{
                    "ID Solicitud",
                    "ID Alumno",
                    "ID Tutor-Materia",
                    "Fecha de solicitud",
                    "Estado"
                }, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);

        JButton btnActualizar = new JButton("Actualizar tabla");

        btnActualizar.addActionListener(e -> cargarSolicitudes());

        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(btnActualizar, BorderLayout.SOUTH);

        cargarSolicitudes();
    }

    private void cargarSolicitudes() {

        modelo.setRowCount(0);

        ArrayList<SolicitudAsesoria> lista =
                controlador.consultarSolicitudes();

        SimpleDateFormat formato =
                new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        for (SolicitudAsesoria solicitud : lista) {

            String fecha = solicitud.getFechaSolicitud() != null
                    ? formato.format(solicitud.getFechaSolicitud())
                    : "";

            modelo.addRow(new Object[]{
                solicitud.getIdSolicitud(),
                solicitud.getIdAlumno(),
                solicitud.getIdTutorMateria(),
                fecha,
                solicitud.getEstado()
            });
        }
    }
}