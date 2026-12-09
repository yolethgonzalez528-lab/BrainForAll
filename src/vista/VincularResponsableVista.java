package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import controlador.VincularResponsableControlador;
import modelo.Sesion;

public class VincularResponsableVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JComboBox<String> cmbResponsables;
    private JComboBox<String> cmbAlumnos;
    private JComboBox<String> cmbParentesco;

    private ArrayList<String[]> responsables;
    private ArrayList<String[]> alumnos;

    private VincularResponsableControlador controlador =
            new VincularResponsableControlador();

    public VincularResponsableVista() {

        if (!Sesion.esAdmin()) {
            JOptionPane.showMessageDialog(
                null,
                "No tienes permiso para acceder a este módulo."
            );
            dispose();
            return;
        }

        setTitle("Brain For All - Vincular responsable y alumno");
        setSize(650, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(panel);

        JLabel lblTitulo = new JLabel(
            "Vincular responsable con alumno",
            JLabel.CENTER
        );

        panel.add(lblTitulo, BorderLayout.NORTH);

        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 10, 15));

        panelCampos.add(new JLabel("Seleccionar responsable:"));

        cmbResponsables = new JComboBox<>();
        panelCampos.add(cmbResponsables);

        panelCampos.add(new JLabel("Seleccionar alumno:"));

        cmbAlumnos = new JComboBox<>();
        panelCampos.add(cmbAlumnos);

        panelCampos.add(new JLabel("Parentesco:"));

        cmbParentesco = new JComboBox<>(new String[] {
            "Madre",
            "Padre",
            "Tutor legal",
            "Abuelo/a",
            "Tío/a",
            "Hermano/a",
            "Otro"
        });

        cmbParentesco.setEditable(true);
        panelCampos.add(cmbParentesco);

        panel.add(panelCampos, BorderLayout.CENTER);

        JButton btnVincular = new JButton("Vincular");
        JButton btnActualizar = new JButton("Actualizar listas");
        JButton btnCerrar = new JButton("Cerrar");

        JPanel panelBotones = new JPanel(new FlowLayout());

        panelBotones.add(btnVincular);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        panel.add(panelBotones, BorderLayout.SOUTH);

        btnVincular.addActionListener(e -> vincular());

        btnActualizar.addActionListener(e -> cargarDatos());

        btnCerrar.addActionListener(e -> dispose());

        cargarDatos();
    }

    private void cargarDatos() {

        cmbResponsables.removeAllItems();
        cmbAlumnos.removeAllItems();

        responsables = controlador.consultarResponsables();
        alumnos = controlador.consultarAlumnos();

        for (String[] responsable : responsables) {

            String nombre = responsable[1] + " "
                    + (responsable[2] == null ? "" : responsable[2]) + " "
                    + (responsable[3] == null ? "" : responsable[3]);

            cmbResponsables.addItem(
                responsable[0] + " - " + nombre.trim()
            );
        }

        for (String[] alumno : alumnos) {

            String nombre = alumno[1] + " "
                    + (alumno[2] == null ? "" : alumno[2]) + " "
                    + (alumno[3] == null ? "" : alumno[3]);

            cmbAlumnos.addItem(
                alumno[0] + " - " + nombre.trim()
                    + " | Grupo: " + alumno[4]
            );
        }

        if (responsables.isEmpty() || alumnos.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Necesitas tener al menos un responsable y un alumno registrados."
            );
        }
    }

    private void vincular() {

        int indiceResponsable = cmbResponsables.getSelectedIndex();
        int indiceAlumno = cmbAlumnos.getSelectedIndex();

        if (indiceResponsable < 0 || indiceAlumno < 0) {

            JOptionPane.showMessageDialog(
                this,
                "Selecciona un responsable y un alumno."
            );

            return;
        }

        String parentesco = cmbParentesco.getSelectedItem() == null
                ? ""
                : cmbParentesco.getSelectedItem().toString().trim();

        if (parentesco.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Escribe o selecciona el parentesco."
            );

            return;
        }

        int idResponsable = Integer.parseInt(
            responsables.get(indiceResponsable)[0]
        );

        int idAlumno = Integer.parseInt(
            alumnos.get(indiceAlumno)[0]
        );

        boolean resultado = controlador.vincularResponsable(
            idResponsable,
            idAlumno,
            parentesco
        );

        if (resultado) {

            JOptionPane.showMessageDialog(
                this,
                "Responsable vinculado correctamente con el alumno."
            );

        } else {

            JOptionPane.showMessageDialog(
                this,
                "No se pudo realizar la vinculación. "
                + "Puede que ya exista o haya ocurrido un error."
            );
        }
    }
}