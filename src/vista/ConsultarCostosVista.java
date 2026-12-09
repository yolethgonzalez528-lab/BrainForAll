package vista;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

import controlador.CostoControlador;
import modelo.Costo;

public class ConsultarCostosVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private CostoControlador controlador;

    public ConsultarCostosVista() {

        controlador = new CostoControlador();

        setTitle("Consultar costos");
        setSize(900, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        modeloTabla = new DefaultTableModel(
                new Object[]{
                    "ID Costo",
                    "ID Solicitud",
                    "Monto Clase",
                    "Porcentaje Comisión",
                    "Monto Comisión",
                    "Estado de Pago",
                    "Fecha de Pago"
                }, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JButton btnActualizar = new JButton("Actualizar lista");
        JButton btnCerrar = new JButton("Cerrar");

        JPanel panelBotones = new JPanel();

        panelBotones.add(btnActualizar);
        panelBotones.add(btnCerrar);

        add(panelBotones, BorderLayout.SOUTH);

        btnActualizar.addActionListener(e -> cargarCostos());

        btnCerrar.addActionListener(e -> dispose());

        cargarCostos();
    }

    private void cargarCostos() {

        modeloTabla.setRowCount(0);

        List<Costo> lista = controlador.consultarCostos();

        for (Costo costo : lista) {

            modeloTabla.addRow(new Object[]{
                costo.getId_costo(),
                costo.getId_solicitud(),
                costo.getMonto_clase(),
                costo.getPorcentaje_comision() + "%",
                costo.getMonto_comision(),
                costo.getEstado_pago(),
                costo.getFecha_pago()
            });
        }

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No hay costos registrados.");
        }
    }
}