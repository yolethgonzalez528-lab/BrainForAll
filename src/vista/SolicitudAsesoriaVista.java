package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Date;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Sesion;
import modelo.SolicitudAsesoria;

import controlador.TutorMateriaControlador;
import controlador.SolicitudAsesoriaControlador;

public class SolicitudAsesoriaVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JComboBox<String> cmbTutores;

    private SolicitudAsesoriaControlador controlador;

    public SolicitudAsesoriaVista() {

        if (!Sesion.haySesion() ||
            !"ALUMNO".equals(Sesion.getRolActual())) {

            JOptionPane.showMessageDialog(
                null,
                "No tienes permisos para acceder."
            );

            dispose();
            return;
        }

        controlador = new SolicitudAsesoriaControlador();

        setTitle("Brain For All - Solicitar asesoría");
        setSize(550, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(panel);

        JLabel titulo = new JLabel(
            "SOLICITAR ASESORÍA",
            JLabel.CENTER
        );

        panel.add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(
            new GridLayout(1, 2, 10, 10)
        );

        formulario.add(new JLabel("Tutor y materia:"));

        cmbTutores = new JComboBox<>();

        formulario.add(cmbTutores);

        panel.add(formulario, BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout());

        JButton btnRegistrar = new JButton("Enviar solicitud");
        JButton btnCancelar = new JButton("Cancelar");

        botones.add(btnRegistrar);
        botones.add(btnCancelar);

        panel.add(botones, BorderLayout.SOUTH);

        cargarTutores();

        btnRegistrar.addActionListener(e -> registrar());

        btnCancelar.addActionListener(e -> dispose());
    }

    // CARGAR TUTORES Y MATERIAS
    private void cargarTutores() {

        TutorMateriaControlador tutorControlador =
            new TutorMateriaControlador();

        ArrayList<String> tutores =
            tutorControlador.consultarTutoresConMaterias();

        cmbTutores.removeAllItems();

        for (String tutor : tutores) {
            cmbTutores.addItem(tutor);
        }

        if (tutores.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No hay tutores disponibles."
            );
        }
    }

    // REGISTRAR SOLICITUD
    private void registrar() {

        String seleccionado =
            (String) cmbTutores.getSelectedItem();

        if (seleccionado == null) {

            JOptionPane.showMessageDialog(
                this,
                "Selecciona un tutor y una materia."
            );

            return;
        }

        try {

            int idTutorMateria = Integer.parseInt(
                seleccionado.split("\\|")[0].trim()
            );

            SolicitudAsesoria solicitud =
                new SolicitudAsesoria();

            solicitud.setIdTutorMateria(idTutorMateria);
            solicitud.setFechaSolicitud(new Date());
            solicitud.setEstado("Pendiente");

            // Buscar el ID del alumno
            controlador.AlumnoControlador alumnoControlador =
                new controlador.AlumnoControlador();

            ArrayList<modelo.Alumno> alumnos =
                alumnoControlador.consultarAlumnos();

            int idAlumno = -1;

            for (modelo.Alumno alumno : alumnos) {

                if (alumno.getId_usuario() ==
                    Sesion.getIdUsuarioActual()) {

                    idAlumno = alumno.getId_alumno();
                    break;
                }
            }

            if (idAlumno == -1) {

                JOptionPane.showMessageDialog(
                    this,
                    "No se encontró tu registro de alumno."
                );

                return;
            }

            solicitud.setIdAlumno(idAlumno);

            if (controlador.registrarSolicitud(solicitud)) {

                JOptionPane.showMessageDialog(
                    this,
                    "¡Tu solicitud se envió correctamente!"
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar la solicitud."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Ocurrió un error al registrar la solicitud."
            );

            e.printStackTrace();
        }
    }
}