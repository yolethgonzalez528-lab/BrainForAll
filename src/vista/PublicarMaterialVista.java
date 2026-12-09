package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;

import javax.swing.border.EmptyBorder;

import modelo.Sesion;
import modelo.Materia;
import modelo.Material;

import controlador.TutorMateriaControlador;
import controlador.MaterialControlador;

public class PublicarMaterialVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JComboBox<Materia> cmbMaterias;
    private JTextField txtTitulo;
    private JComboBox<String> cmbTipo;
    private JTextArea txtDescripcion;
    private JTextField txtUrl;

    public PublicarMaterialVista() {

        if (!Sesion.haySesion() ||
            !"TUTOR".equals(Sesion.getRolActual())) {

            JOptionPane.showMessageDialog(
                null,
                "No tienes permisos para acceder."
            );

            dispose();
            return;
        }

        setTitle("Brain For All - Publicar material");
        setSize(600, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(panel);

        JLabel titulo = new JLabel(
            "PUBLICAR MATERIAL DE ESTUDIO",
            JLabel.CENTER
        );

        panel.add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(
            new GridLayout(5, 2, 10, 15)
        );

        cmbMaterias = new JComboBox<>();

        txtTitulo = new JTextField();

        cmbTipo = new JComboBox<>(new String[]{
            "PDF",
            "Video",
            "Enlace",
            "Presentación",
            "Documento",
            "Otro"
        });

        txtDescripcion = new JTextArea(4, 20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);

        txtUrl = new JTextField();

        formulario.add(new JLabel("Materia:"));
        formulario.add(cmbMaterias);

        formulario.add(new JLabel("Título:"));
        formulario.add(txtTitulo);

        formulario.add(new JLabel("Tipo de material:"));
        formulario.add(cmbTipo);

        formulario.add(new JLabel("Descripción:"));
        formulario.add(new JScrollPane(txtDescripcion));

        formulario.add(new JLabel("URL del material:"));
        formulario.add(txtUrl);

        panel.add(formulario, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();

        JButton btnPublicar = new JButton("Publicar material");
        JButton btnCancelar = new JButton("Cancelar");

        panelBotones.add(btnPublicar);
        panelBotones.add(btnCancelar);

        panel.add(panelBotones, BorderLayout.SOUTH);

        cargarMaterias();

        btnPublicar.addActionListener(e -> publicarMaterial());

        btnCancelar.addActionListener(e -> dispose());
    }

    private void cargarMaterias() {

        TutorMateriaControlador controlador =
            new TutorMateriaControlador();

        ArrayList<Materia> materias =
            controlador.consultarMateriasPorUsuario(
                Sesion.getIdUsuarioActual()
            );

        cmbMaterias.removeAllItems();

        for (Materia materia : materias) {
            cmbMaterias.addItem(materia);
        }

        if (materias.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No tienes materias asignadas."
            );
        }
    }

    private void publicarMaterial() {

        Materia materiaSeleccionada =
            (Materia) cmbMaterias.getSelectedItem();

        String titulo = txtTitulo.getText().trim();
        String tipo = (String) cmbTipo.getSelectedItem();
        String descripcion = txtDescripcion.getText().trim();
        String url = txtUrl.getText().trim();

        if (materiaSeleccionada == null) {

            JOptionPane.showMessageDialog(
                this,
                "Selecciona una materia."
            );

            return;
        }

        if (titulo.isEmpty() || url.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "El título y la URL son obligatorios."
            );

            return;
        }

        Material material = new Material();

        material.setId_materia(
            materiaSeleccionada.getId_materia()
        );

        material.setTitulo(titulo);
        material.setTipo_material(tipo);
        material.setDescripcion(descripcion);
        material.setUrl_archivo(url);

        MaterialControlador controlador =
            new MaterialControlador();

        boolean resultado = controlador.publicarMaterial(
            material,
            Sesion.getIdUsuarioActual()
        );

        if (resultado) {

            JOptionPane.showMessageDialog(
                this,
                "¡Material publicado correctamente!"
            );

            txtTitulo.setText("");
            txtDescripcion.setText("");
            txtUrl.setText("");

        } else {

            JOptionPane.showMessageDialog(
                this,
                "No se pudo publicar el material."
            );
        }
    }
}