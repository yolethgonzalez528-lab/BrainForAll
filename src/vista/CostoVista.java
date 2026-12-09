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

public class CostoVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtIdSolicitud;
    private JTextField txtMontoClase;
    private JTextField txtPorcentajeComision;
    private JTextField txtMontoComision;
    private JTextField txtEstadoPago;
    private JTextField txtFechaPago;

    private CostoControlador controlador;

    public CostoVista() {

        controlador = new CostoControlador();

        setTitle("Registrar costo");
        setSize(450, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("ID de solicitud:"));
        txtIdSolicitud = new JTextField();
        panel.add(txtIdSolicitud);

        panel.add(new JLabel("Monto de clase:"));
        txtMontoClase = new JTextField();
        panel.add(txtMontoClase);

        panel.add(new JLabel("Porcentaje de comisión:"));
        txtPorcentajeComision = new JTextField();
        panel.add(txtPorcentajeComision);

        panel.add(new JLabel("Monto de comisión:"));
        txtMontoComision = new JTextField();
        panel.add(txtMontoComision);

        panel.add(new JLabel("Estado de pago:"));
        txtEstadoPago = new JTextField();
        panel.add(txtEstadoPago);

        panel.add(new JLabel("Fecha de pago (dd/MM/yyyy):"));
        txtFechaPago = new JTextField();
        panel.add(txtFechaPago);

        JButton btnRegistrar = new JButton("Registrar");
        JButton btnLimpiar = new JButton("Limpiar");

        panel.add(btnRegistrar);
        panel.add(btnLimpiar);

        add(panel, BorderLayout.CENTER);

        btnRegistrar.addActionListener(e -> registrarCosto());
        btnLimpiar.addActionListener(e -> limpiarCampos());
    }

    private void registrarCosto() {

        try {

            int idSolicitud = Integer.parseInt(txtIdSolicitud.getText().trim());

            double montoClase = Double.parseDouble(
                    txtMontoClase.getText().trim());

            double porcentaje = Double.parseDouble(
                    txtPorcentajeComision.getText().trim());

            double montoComision = Double.parseDouble(
                    txtMontoComision.getText().trim());

            String estado = txtEstadoPago.getText().trim();

            if (idSolicitud <= 0 || montoClase < 0
                    || porcentaje < 0 || montoComision < 0
                    || estado.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Verifica los datos. No se permiten valores negativos ni campos vacíos.");

                return;
            }

            Date fechaPago = null;

            if (!txtFechaPago.getText().trim().isEmpty()) {

                SimpleDateFormat formato =
                        new SimpleDateFormat("dd/MM/yyyy");

                formato.setLenient(false);

                fechaPago = formato.parse(txtFechaPago.getText().trim());
            }

            Costo costo = new Costo(
                    0,
                    idSolicitud,
                    montoClase,
                    porcentaje,
                    montoComision,
                    estado,
                    fechaPago
            );

            boolean registrado = controlador.registrarCosto(costo);

            if (registrado) {

                JOptionPane.showMessageDialog(this,
                        "Costo registrado correctamente.");

                limpiarCampos();

            } else {

                JOptionPane.showMessageDialog(this,
                        "No fue posible registrar el costo. Verifica que la solicitud exista y que no tenga otro costo registrado.");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Los campos numéricos deben contener valores válidos.");

        } catch (java.text.ParseException e) {

            JOptionPane.showMessageDialog(this,
                    "La fecha debe tener el formato dd/MM/yyyy.");

        }
    }

    private void limpiarCampos() {

        txtIdSolicitud.setText("");
        txtMontoClase.setText("");
        txtPorcentajeComision.setText("");
        txtMontoComision.setText("");
        txtEstadoPago.setText("");
        txtFechaPago.setText("");
    }
}