package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import modelo.Costo;

public class CostoControlador {

    // CONECTAR CON MYSQL
    public Connection conectar() {

        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/BrainForAll",
                "root",
                ""
            );

        } catch (SQLException e) {
            System.out.println("Error al conectar con MySQL");
            e.printStackTrace();
            return null;
        }
    }

    // REGISTRAR COSTO
    public boolean registrarCosto(Costo costo) {

        String sql = "INSERT INTO costo "
                + "(id_solicitud, monto_clase, porcentaje_comision, "
                + "monto_comision, estado_pago, fecha_pago) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setInt(1, costo.getId_solicitud());
                ps.setDouble(2, costo.getMonto_clase());
                ps.setDouble(3, costo.getPorcentaje_comision());
                ps.setDouble(4, costo.getMonto_comision());
                ps.setString(5, costo.getEstado_pago());

                if (costo.getFecha_pago() != null) {
                    ps.setTimestamp(6,
                        new Timestamp(costo.getFecha_pago().getTime()));
                } else {
                    ps.setNull(6, java.sql.Types.TIMESTAMP);
                }

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error al registrar costo: " + e.getMessage());
            return false;
        }
    }

    // CONSULTAR TODOS LOS COSTOS
    public List<Costo> consultarCostos() {

        List<Costo> lista = new ArrayList<>();

        String sql = "SELECT * FROM costo ORDER BY id_costo";

        try (Connection conexion = conectar()) {

            if (conexion == null) {
                return lista;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Costo costo = new Costo(
                        rs.getInt("id_costo"),
                        rs.getInt("id_solicitud"),
                        rs.getDouble("monto_clase"),
                        rs.getDouble("porcentaje_comision"),
                        rs.getDouble("monto_comision"),
                        rs.getString("estado_pago"),
                        rs.getTimestamp("fecha_pago")
                    );

                    lista.add(costo);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar costos: " + e.getMessage());
        }

        return lista;
    }

    // ACTUALIZAR COSTO
    public boolean actualizarCosto(Costo costo) {

        String sql = "UPDATE costo SET id_solicitud = ?, "
                + "monto_clase = ?, porcentaje_comision = ?, "
                + "monto_comision = ?, estado_pago = ?, fecha_pago = ? "
                + "WHERE id_costo = ?";

        try (Connection conexion = conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setInt(1, costo.getId_solicitud());
                ps.setDouble(2, costo.getMonto_clase());
                ps.setDouble(3, costo.getPorcentaje_comision());
                ps.setDouble(4, costo.getMonto_comision());
                ps.setString(5, costo.getEstado_pago());

                if (costo.getFecha_pago() != null) {
                    ps.setTimestamp(6,
                        new Timestamp(costo.getFecha_pago().getTime()));
                } else {
                    ps.setNull(6, java.sql.Types.TIMESTAMP);
                }

                ps.setInt(7, costo.getId_costo());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar costo: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR COSTO
    public boolean eliminarCosto(int idCosto) {

        String sql = "DELETE FROM costo WHERE id_costo = ?";

        try (Connection conexion = conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setInt(1, idCosto);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar costo: " + e.getMessage());
            return false;
        }
    }

    // BUSCAR COSTO POR ID
    public Costo buscarCosto(int idCosto) {

        String sql = "SELECT * FROM costo WHERE id_costo = ?";

        try (Connection conexion = conectar()) {

            if (conexion == null) {
                return null;
            }

            try (PreparedStatement ps = conexion.prepareStatement(sql)) {

                ps.setInt(1, idCosto);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Costo(
                            rs.getInt("id_costo"),
                            rs.getInt("id_solicitud"),
                            rs.getDouble("monto_clase"),
                            rs.getDouble("porcentaje_comision"),
                            rs.getDouble("monto_comision"),
                            rs.getString("estado_pago"),
                            rs.getTimestamp("fecha_pago")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar costo: " + e.getMessage());
        }

        return null;
    }
}