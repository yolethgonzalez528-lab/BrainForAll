package modelo;

import java.util.Date;

public class Costo {

    private int id_costo;
    private int id_solicitud;
    private double monto_clase;
    private double porcentaje_comision;
    private double monto_comision;
    private String estado_pago;
    private Date fecha_pago;

    public Costo() {
    }

    public Costo(int id_costo, int id_solicitud,
            double monto_clase, double porcentaje_comision,
            double monto_comision, String estado_pago,
            Date fecha_pago) {

        this.id_costo = id_costo;
        this.id_solicitud = id_solicitud;
        this.monto_clase = monto_clase;
        this.porcentaje_comision = porcentaje_comision;
        this.monto_comision = monto_comision;
        this.estado_pago = estado_pago;
        this.fecha_pago = fecha_pago;
    }

    public int getId_costo() {
        return id_costo;
    }

    public void setId_costo(int id_costo) {
        this.id_costo = id_costo;
    }

    public int getId_solicitud() {
        return id_solicitud;
    }

    public void setId_solicitud(int id_solicitud) {
        this.id_solicitud = id_solicitud;
    }

    public double getMonto_clase() {
        return monto_clase;
    }

    public void setMonto_clase(double monto_clase) {
        this.monto_clase = monto_clase;
    }

    public double getPorcentaje_comision() {
        return porcentaje_comision;
    }

    public void setPorcentaje_comision(double porcentaje_comision) {
        this.porcentaje_comision = porcentaje_comision;
    }

    public double getMonto_comision() {
        return monto_comision;
    }

    public void setMonto_comision(double monto_comision) {
        this.monto_comision = monto_comision;
    }

    public String getEstado_pago() {
        return estado_pago;
    }

    public void setEstado_pago(String estado_pago) {
        this.estado_pago = estado_pago;
    }

    public Date getFecha_pago() {
        return fecha_pago;
    }

    public void setFecha_pago(Date fecha_pago) {
        this.fecha_pago = fecha_pago;
    }

    @Override
    public String toString() {
        return "Costo " + id_costo;
    }
}