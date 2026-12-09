package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;

import modelo.Usuario;
import controlador.UsuarioControlador;

public class ConsultarUsuariosVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;

    private UsuarioControlador controlador;

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            ConsultarUsuariosVista ventana = new ConsultarUsuariosVista();
            ventana.setVisible(true);
        });
    }

    public ConsultarUsuariosVista() {

        controlador = new UsuarioControlador();

        setTitle("Brain for All - Consultar usuarios");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 650, 400);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JLabel titulo = new JLabel("USUARIOS REGISTRADOS", JLabel.CENTER);
        contentPane.add(titulo, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(
            new Object[]{"ID", "Nombre de usuario", "Correo electrónico", "Fecha de registro"}, 0
        ) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaUsuarios = new JTable(modeloTabla);

        JScrollPane scrollPane = new JScrollPane(tablaUsuarios);
        contentPane.add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnActualizar = new JButton("Actualizar tabla");
        JButton btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        btnActualizar.addActionListener(e -> cargarUsuarios());

        btnCerrar.addActionListener(e -> dispose());

        cargarUsuarios();
    }

    private void cargarUsuarios() {

        modeloTabla.setRowCount(0);

        ArrayList<Usuario> lista = controlador.consultarUsuarios();

        for (Usuario usuario : lista) {

            modeloTabla.addRow(new Object[]{
                usuario.getId_usuario(),
                usuario.getUsername(),
                usuario.getEmail(),
                usuario.getFecha_registro()
            });
        }

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No hay usuarios registrados.");
        }
    }
}