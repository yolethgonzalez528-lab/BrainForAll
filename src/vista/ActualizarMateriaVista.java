package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Materia;
import controlador.MateriaControlador;

public class ActualizarMateriaVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<Materia> cmbMateria;
    private JTextField txtNombre;

    private JButton btnActualizar;
    private JButton btnCerrar;

    private MateriaControlador materiaControlador;

    public ActualizarMateriaVista() {

        materiaControlador = new MateriaControlador();

        setTitle("Actualizar materia");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 250);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelDatos = new JPanel(new GridLayout(2, 2, 10, 10));

        panelDatos.add(new JLabel("Seleccionar materia:"));

        cmbMateria = new JComboBox<>();
        panelDatos.add(cmbMateria);

        panelDatos.add(new JLabel("Nombre:"));

        txtNombre = new JTextField();
        panelDatos.add(txtNombre);

        contentPane.add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnActualizar = new JButton("Actualizar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        cmbMateria.addActionListener(e -> cargarDatosMateria());

        btnActualizar.addActionListener(e -> actualizarMateria());

        btnCerrar.addActionListener(e -> dispose());

        cargarMaterias();
    }

    private void cargarMaterias() {

        cmbMateria.removeAllItems();

        ArrayList<Materia> lista = materiaControlador.consultarMaterias();

        if (lista != null) {
            for (Materia materia : lista) {
                cmbMateria.addItem(materia);
            }
        }

        boolean hayMaterias = cmbMateria.getItemCount() > 0;

        btnActualizar.setEnabled(hayMaterias);

        if (hayMaterias) {
            cargarDatosMateria();
        } else {
            limpiarCampos();

            JOptionPane.showMessageDialog(this,
                    "No hay materias registradas.");
        }
    }

    private void cargarDatosMateria() {

        Materia materia = (Materia) cmbMateria.getSelectedItem();

        if (materia != null) {
            txtNombre.setText(materia.getNombre());
        } else {
            limpiarCampos();
        }
    }

    private void actualizarMateria() {

        Materia materia = (Materia) cmbMateria.getSelectedItem();

        if (materia == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona una materia.");
            return;
        }

        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa el nombre de la materia.");
            return;
        }

        if (nombre.length() > 100) {
            JOptionPane.showMessageDialog(this,
                    "El nombre no puede superar los 100 caracteres.");
            return;
        }

        materia.setNombre(nombre);

        boolean actualizado = materiaControlador.actualizarMateria(materia);

        if (actualizado) {
            JOptionPane.showMessageDialog(this,
                    "Materia actualizada correctamente.");

            cargarMaterias();

        } else {
            JOptionPane.showMessageDialog(this,
                    "No fue posible actualizar la materia.");
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
    }
}