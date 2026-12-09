package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;

import modelo.Materia;
import controlador.MateriaControlador;

public class ConsultarMateriasVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTable tablaMaterias;
    private DefaultTableModel modeloTabla;

    private JButton btnActualizar;
    private JButton btnCerrar;

    private MateriaControlador materiaControlador;

    public ConsultarMateriasVista() {

        materiaControlador = new MateriaControlador();

        setTitle("Consultar materias");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 550, 400);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        String[] columnas = {
            "ID Materia",
            "Nombre"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaMaterias = new JTable(modeloTabla);

        JScrollPane scrollPane = new JScrollPane(tablaMaterias);
        contentPane.add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnActualizar = new JButton("Actualizar lista");
        btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        btnActualizar.addActionListener(e -> cargarMaterias());

        btnCerrar.addActionListener(e -> dispose());

        cargarMaterias();
    }

    private void cargarMaterias() {

        modeloTabla.setRowCount(0);

        ArrayList<Materia> lista = materiaControlador.consultarMaterias();

        if (lista != null && !lista.isEmpty()) {

            for (Materia materia : lista) {

                Object[] fila = {
                    materia.getId_materia(),
                    materia.getNombre()
                };

                modeloTabla.addRow(fila);
            }

        } else {
            JOptionPane.showMessageDialog(this,
                    "No hay materias registradas.");
        }
    }
}