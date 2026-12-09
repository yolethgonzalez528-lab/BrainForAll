package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.CostoControlador;
import modelo.Costo;

public class ActualizarCostoVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtIdCosto;
    private JTextField txtIdSolicitud;
    private JTextField txtMontoClase;
    private JTextField txtPorcentaje;
    private JTextField txtMontoComision;
    private JTextField txtEstado;
    private JTextField txtFecha;

    private CostoControlador controlador;

    public ActualizarCostoVista() {

        controlador = new CostoControlador();

        setTitle("Actualizar costo");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 10));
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

        panel.add(new JLabel("Fecha de pago (dd/MM/yyyy):"));
        txtFecha = new JTextField();
        panel.add(txtFecha);

        JButton btnBuscar = new JButton("Buscar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnCerrar = new JButton("Cerrar");

        panel.add(btnBuscar);
        panel.add(btnActualizar);
        panel.add(btnLimpiar);
        panel.add(btnCerrar);

        add(panel, BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscarCosto());
        btnActualizar.addActionListener(e -> actualizarCosto());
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

                if (costo.getFecha_pago() != null) {

                    SimpleDateFormat formato =
                            new SimpleDateFormat("dd/MM/yyyy");

                    txtFecha.setText(
                            formato.format(costo.getFecha_pago()));

                } else {
                    txtFecha.setText("");
                }

                desbloquearCampos();

                JOptionPane.showMessageDialog(this,
                        "Costo encontrado correctamente.");

            } else {

                JOptionPane.showMessageDialog(this,
                        "No se encontró el costo.");

                limpiarDatos();
                bloquearCampos();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "El ID debe ser un número entero válido.");
        }
    }

    private void actualizarCosto() {

        try {

            int id = Integer.parseInt(txtIdCosto.getText().trim());

            int idSolicitud = Integer.parseInt(
                    txtIdSolicitud.getText().trim());

            double montoClase = Double.parseDouble(
                    txtMontoClase.getText().trim());

            double porcentaje = Double.parseDouble(
                    txtPorcentaje.getText().trim());

            double montoComision = Double.parseDouble(
                    txtMontoComision.getText().trim());

            String estado = txtEstado.getText().trim();

            if (id <= 0 || idSolicitud <= 0
                    || montoClase < 0 || porcentaje < 0
                    || montoComision < 0 || estado.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Verifica los datos. No se permiten valores negativos ni campos vacíos.");

                return;
            }

            Date fechaPago = null;

            if (!txtFecha.getText().trim().isEmpty()) {

                SimpleDateFormat formato =
                        new SimpleDateFormat("dd/MM/yyyy");

                formato.setLenient(false);

                fechaPago = formato.parse(txtFecha.getText().trim());
            }

            Costo costo = new Costo(
                    id,
                    idSolicitud,
                    montoClase,
                    porcentaje,
                    montoComision,
                    estado,
                    fechaPago
            );

            boolean actualizado =
                    controlador.actualizarCosto(costo);

            if (actualizado) {

                JOptionPane.showMessageDialog(this,
                        "Costo actualizado correctamente.");

                limpiarCampos();

            } else {

                JOptionPane.showMessageDialog(this,
                        "No fue posible actualizar el costo. Verifica que la solicitud exista y que no esté asociada a otro costo.");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Verifica los campos numéricos.");

        } catch (java.text.ParseException e) {

            JOptionPane.showMessageDialog(this,
                    "La fecha debe tener el formato dd/MM/yyyy.");
        }
    }

    private void limpiarCampos() {

        txtIdCosto.setText("");
        limpiarDatos();
        bloquearCampos();
    }

    private void limpiarDatos() {

        txtIdSolicitud.setText("");
        txtMontoClase.setText("");
        txtPorcentaje.setText("");
        txtMontoComision.setText("");
        txtEstado.setText("");
        txtFecha.setText("");
    }

    private void bloquearCampos() {

        txtIdSolicitud.setEditable(false);
        txtMontoClase.setEditable(false);
        txtPorcentaje.setEditable(false);
        txtMontoComision.setEditable(false);
        txtEstado.setEditable(false);
        txtFecha.setEditable(false);
    }

    private void desbloquearCampos() {

        txtIdSolicitud.setEditable(true);
        txtMontoClase.setEditable(true);
        txtPorcentaje.setEditable(true);
        txtMontoComision.setEditable(true);
        txtEstado.setEditable(true);
        txtFecha.setEditable(true);
    }
}