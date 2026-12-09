package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Materia;
import controlador.MateriaControlador;

public class MateriaVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField txtNombre;

    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    private MateriaControlador materiaControlador;

    public MateriaVista() {

        materiaControlador = new MateriaControlador();

        setTitle("Registrar materia");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 220);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelDatos = new JPanel(new GridLayout(1, 2, 10, 10));

        panelDatos.add(new JLabel("Nombre de la materia:"));

        txtNombre = new JTextField();
        panelDatos.add(txtNombre);

        contentPane.add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnGuardar = new JButton("Guardar");
        btnLimpiar = new JButton("Limpiar");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardarMateria());

        btnLimpiar.addActionListener(e -> limpiarCampos());

        btnCerrar.addActionListener(e -> dispose());
    }

    private void guardarMateria() {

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

        Materia materia = new Materia();
        materia.setNombre(nombre);

        boolean guardado = materiaControlador.guardarMateria(materia);

        if (guardado) {
            JOptionPane.showMessageDialog(this,
                    "Materia registrada correctamente.");

            limpiarCampos();

        } else {
            JOptionPane.showMessageDialog(this,
                    "No fue posible registrar la materia. "
                    + "Verifica que no esté registrada anteriormente.");
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtNombre.requestFocus();
    }
}