package modelo;

import java.util.Date;

public class SolicitudAsesoria {

    private int idSolicitud;
    private int idAlumno;
    private int idTutorMateria;
    private Date fechaSolicitud;
    private String estado;

    public SolicitudAsesoria() {
    }

    public SolicitudAsesoria(int idSolicitud, int idAlumno,
            int idTutorMateria, Date fechaSolicitud, String estado) {
        this.idSolicitud = idSolicitud;
        this.idAlumno = idAlumno;
        this.idTutorMateria = idTutorMateria;
        this.fechaSolicitud = fechaSolicitud;
        this.estado = estado;
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(int idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    public int getIdTutorMateria() {
        return idTutorMateria;
    }

    public void setIdTutorMateria(int idTutorMateria) {
        this.idTutorMateria = idTutorMateria;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Solicitud " + idSolicitud;
    }
}