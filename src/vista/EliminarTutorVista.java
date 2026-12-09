package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Tutor;
import controlador.TutorControlador;

public class EliminarTutorVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JComboBox<Tutor> cmbTutor;

    private JLabel lblId;
    private JLabel lblNombre;
    private JLabel lblEspecialidad;
    private JLabel lblCorreo;

    private JButton btnEliminar;
    private JButton btnCerrar;

    private TutorControlador tutorControlador;

    public EliminarTutorVista() {

        tutorControlador = new TutorControlador();

        setTitle("Eliminar tutor");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 500, 350);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelDatos = new JPanel(new GridLayout(5, 2, 10, 10));

        panelDatos.add(new JLabel("Seleccionar tutor:"));
        cmbTutor = new JComboBox<>();
        panelDatos.add(cmbTutor);

        panelDatos.add(new JLabel("ID:"));
        lblId = new JLabel("-");
        panelDatos.add(lblId);

        panelDatos.add(new JLabel("Nombre completo:"));
        lblNombre = new JLabel("-");
        panelDatos.add(lblNombre);

        panelDatos.add(new JLabel("Especialidad:"));
        lblEspecialidad = new JLabel("-");
        panelDatos.add(lblEspecialidad);

        panelDatos.add(new JLabel("Correo:"));
        lblCorreo = new JLabel("-");
        panelDatos.add(lblCorreo);

        contentPane.add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnEliminar = new JButton("Eliminar tutor");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        cmbTutor.addActionListener(e -> mostrarDatosTutor());

        btnEliminar.addActionListener(e -> eliminarTutor());

        btnCerrar.addActionListener(e -> dispose());

        cargarTutores();
    }

    private void cargarTutores() {

        cmbTutor.removeAllItems();

        ArrayList<Tutor> lista = tutorControlador.consultarTutores();

        if (lista != null) {
            for (Tutor tutor : lista) {
                cmbTutor.addItem(tutor);
            }
        }

        boolean hayTutores = cmbTutor.getItemCount() > 0;

        btnEliminar.setEnabled(hayTutores);

        if (hayTutores) {
            mostrarDatosTutor();
        } else {
            limpiarDatos();
            JOptionPane.showMessageDialog(this,
                    "No hay tutores registrados.");
        }
    }

    private void mostrarDatosTutor() {

        Tutor tutor = (Tutor) cmbTutor.getSelectedItem();

        if (tutor != null) {
            lblId.setText(String.valueOf(tutor.getId_tutor()));

            lblNombre.setText(tutor.getNombre() + " "
                    + tutor.getApellido_paterno() + " "
                    + tutor.getApellido_materno());

            lblEspecialidad.setText(tutor.getEspecialidad());
            lblCorreo.setText(tutor.getCorreo());
        } else {
            limpiarDatos();
        }
    }

    private void limpiarDatos() {

        lblId.setText("-");
        lblNombre.setText("-");
        lblEspecialidad.setText("-");
        lblCorreo.setText("-");
    }

    private void eliminarTutor() {

        Tutor tutor = (Tutor) cmbTutor.getSelectedItem();

        if (tutor == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un tutor.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Estás seguro de eliminar este tutor?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {

            boolean eliminado = tutorControlador.eliminarTutor(
                    tutor.getId_tutor());

            if (eliminado) {
                JOptionPane.showMessageDialog(this,
                        "Tutor eliminado correctamente.");

                cargarTutores();

            } else {
                JOptionPane.showMessageDialog(this,
                        "No fue posible eliminar el tutor. "
                        + "Verifica si está relacionado con otros registros.");
            }
        }
    }
}