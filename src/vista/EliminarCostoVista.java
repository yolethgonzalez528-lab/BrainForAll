package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.CostoControlador;
import modelo.Costo;

public class EliminarCostoVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtIdCosto;
    private JTextField txtIdSolicitud;
    private JTextField txtMontoClase;
    private JTextField txtPorcentaje;
    private JTextField txtMontoComision;
    private JTextField txtEstado;

    private CostoControlador controlador;

    public EliminarCostoVista() {

        controlador = new CostoControlador();

        setTitle("Eliminar costo");
        setSize(500, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("ID del costo:"));
        txtIdCosto = new JTextField();
        panel.add(txtIdCosto);

        panel.add(new JLabel("ID de solicitud:"));
        txtIdSolicitud = new JTextField();
        panel.add(txtIdSolicitud);

        panel.add(new JLabel("Monto de clase:"));
        txtMontoClase = new JTextField();
        panel.add(txtMontoClase);

        panel.add(new JLabel("Porcentaje de comisión:"));
        txtPorcentaje = new JTextField();
        panel.add(txtPorcentaje);

        panel.add(new JLabel("Monto de comisión:"));
        txtMontoComision = new JTextField();
        panel.add(txtMontoComision);

        panel.add(new JLabel("Estado de pago:"));
        txtEstado = new JTextField();
        panel.add(txtEstado);

        JButton btnBuscar = new JButton("Buscar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCerrar = new JButton("Cerrar");

        panel.add(btnBuscar);
        panel.add(btnEliminar);
        panel.add(btnLimpiar);
        panel.add(btnCerrar);

        add(panel, BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscarCosto());
        btnEliminar.addActionListener(e -> eliminarCosto());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnCerrar.addActionListener(e -> dispose());

        bloquearCampos();
    }

    private void buscarCosto() {

        try {

            int id = Integer.parseInt(txtIdCosto.getText().trim());

            if (id <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Ingresa un ID válido.");
                return;
            }

            Costo costo = controlador.buscarCosto(id);

            if (costo != null) {

                txtIdSolicitud.setText(
                        String.valueOf(costo.getId_solicitud()));

                txtMontoClase.setText(
                        String.valueOf(costo.getMonto_clase()));

                txtPorcentaje.setText(
                        String.valueOf(costo.getPorcentaje_comision()));

                txtMontoComision.setText(
                        String.valueOf(costo.getMonto_comision()));

                txtEstado.setText(costo.getEstado_pago());

                JOptionPane.showMessageDialog(this,
                        "Costo encontrado correctamente.");

                txtIdCosto.setEditable(false);

            } else {

                JOptionPane.showMessageDialog(this,
                        "No se encontró el costo.");

                limpiarDatos();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "El ID debe ser un número entero válido.");
        }
    }

    private void eliminarCosto() {

        try {

            int id = Integer.parseInt(txtIdCosto.getText().trim());

            if (id <= 0 || txtIdSolicitud.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Primero busca un costo válido.");
                return;
            }

            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Estás seguro de eliminar este costo?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == JOptionPane.YES_OPTION) {

                boolean eliminado = controlador.eliminarCosto(id);

                if (eliminado) {

                    JOptionPane.showMessageDialog(this,
                            "Costo eliminado correctamente.");

                    limpiarCampos();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "No fue posible eliminar el costo.");
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Ingresa un ID válido.");
        }
    }

    private void limpiarCampos() {

        txtIdCosto.setText("");
        limpiarDatos();
        txtIdCosto.setEditable(true);
    }

    private void limpiarDatos() {

        txtIdSolicitud.setText("");
        txtMontoClase.setText("");
        txtPorcentaje.setText("");
        txtMontoComision.setText("");
        txtEstado.setText("");
    }

    private void bloquearCampos() {

        txtIdSolicitud.setEditable(false);
        txtMontoClase.setEditable(false);
        txtPorcentaje.setEditable(false);
        txtMontoComision.setEditable(false);
        txtEstado.setEditable(false);
    }
}