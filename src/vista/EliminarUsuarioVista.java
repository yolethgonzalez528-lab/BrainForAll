package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Usuario;
import controlador.UsuarioControlador;

public class EliminarUsuarioVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JComboBox<Usuario> cmbUsuarios;
    private JButton btnEliminar;

    private UsuarioControlador controlador;

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            EliminarUsuarioVista ventana = new EliminarUsuarioVista();
            ventana.setVisible(true);
        });
    }

    public EliminarUsuarioVista() {

        controlador = new UsuarioControlador();

        setTitle("Brain For All - Eliminar usuario");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 230);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        JLabel titulo = new JLabel("ELIMINAR USUARIO", JLabel.CENTER);
        contentPane.add(titulo, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));

        panelCentral.add(
            new JLabel("Selecciona el usuario que deseas eliminar:"),
            BorderLayout.NORTH
        );

        cmbUsuarios = new JComboBox<>();
        panelCentral.add(cmbUsuarios, BorderLayout.CENTER);

        contentPane.add(panelCentral, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        btnEliminar = new JButton("Eliminar");
        JButton btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);

        btnEliminar.addActionListener(e -> eliminarUsuario());

        btnCerrar.addActionListener(e -> dispose());

        cargarListaUsuarios();
    }

    private void cargarListaUsuarios() {

        cmbUsuarios.removeAllItems();

        try {

            ArrayList<Usuario> lista = controlador.consultarUsuarios();

            if (lista != null) {

                for (Usuario usuario : lista) {
                    cmbUsuarios.addItem(usuario);
                }
            }

            boolean hayUsuarios =
                cmbUsuarios.getItemCount() > 0;

            cmbUsuarios.setEnabled(hayUsuarios);
            btnEliminar.setEnabled(hayUsuarios);

            if (!hayUsuarios) {
                JOptionPane.showMessageDialog(
                    this,
                    "No hay usuarios registrados."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al cargar los usuarios:\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void eliminarUsuario() {

        Usuario usuario =
            (Usuario) cmbUsuarios.getSelectedItem();

        if (usuario == null) {

            JOptionPane.showMessageDialog(
                this,
                "Selecciona un usuario."
            );

            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Estás seguro de que deseas eliminar al usuario "
                + usuario.getUsername() + "?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            boolean resultado = controlador.eliminarUsuario(
                usuario.getId_usuario()
            );

            if (resultado) {

                JOptionPane.showMessageDialog(
                    this,
                    "Usuario eliminado correctamente."
                );

                cargarListaUsuarios();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "No se pudo eliminar el usuario.\n"
                    + "Verifica sus relaciones en la base de datos.",
                    "Eliminación no realizada",
                    JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Ocurrió un error al eliminar el usuario:\n"
                + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}