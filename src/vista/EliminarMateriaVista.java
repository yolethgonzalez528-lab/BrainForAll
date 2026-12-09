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

import modelo.Materia;
import controlador.MateriaControlador;

public class EliminarMateriaVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JComboBox<Materia> cmbMateria;
    private JLabel lblId;
    private JLabel lblNombre;

    private JButton btnEliminar;
    private JButton btnCerrar;

    private MateriaControlador materiaControlador;

    public EliminarMateriaVista() {

        materiaControlador = new MateriaControlador();

        setTitle("Eliminar materia");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 280);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelDatos = new JPanel(new GridLayout(3, 2, 10, 10));

        panelDatos.add(new JLabel("Seleccionar materia:"));

        cmbMateria = new JComboBox<>();
        panelDatos.add(cmbMateria);

        panelDatos.add(new JLabel("ID:"));

        lblId = new JLabel("-");
        panelDatos.add(lblId);

        panelDatos.add(new JLabel("Nombre:"));

        lblNombre = new JLabel("-");
        panelDatos.add(lblNombre);

        contentPane.add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnEliminar = new JButton("Eliminar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        cmbMateria.addActionListener(e -> mostrarDatosMateria());

        btnEliminar.addActionListener(e -> eliminarMateria());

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

        btnEliminar.setEnabled(hayMaterias);

        if (hayMaterias) {
            mostrarDatosMateria();
        } else {
            limpiarDatos();

            JOptionPane.showMessageDialog(this,
                    "No hay materias registradas.");
        }
    }

    private void mostrarDatosMateria() {

        Materia materia = (Materia) cmbMateria.getSelectedItem();

        if (materia != null) {
            lblId.setText(String.valueOf(materia.getId_materia()));
            lblNombre.setText(materia.getNombre());
        } else {
            limpiarDatos();
        }
    }

    private void limpiarDatos() {
        lblId.setText("-");
        lblNombre.setText("-");
    }

    private void eliminarMateria() {

        Materia materia = (Materia) cmbMateria.getSelectedItem();

        if (materia == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona una materia.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Estás seguro de eliminar esta materia?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {

            boolean eliminado = materiaControlador.eliminarMateria(
                    materia.getId_materia());

            if (eliminado) {
                JOptionPane.showMessageDialog(this,
                        "Materia eliminada correctamente.");

                cargarMaterias();

            } else {
                JOptionPane.showMessageDialog(this,
                        "No fue posible eliminar la materia. "
                        + "Verifica si está relacionada con otras tablas.");
            }
        }
    }
}