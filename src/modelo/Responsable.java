package modelo;

public class Responsable {

    private int id_responsable;
    private int id_alumno;
    private String nombre;
    private String parentesco;
    private String telefono;
    private String correo;

    public Responsable() {
    }

    public Responsable(int id_responsable, int id_alumno,
            String nombre, String parentesco,
            String telefono, String correo) {

        this.id_responsable = id_responsable;
        this.id_alumno = id_alumno;
        this.nombre = nombre;
        this.parentesco = parentesco;
        this.telefono = telefono;
        this.correo = correo;
    }

    public int getId_responsable() {
        return id_responsable;
    }

    public void setId_responsable(int id_responsable) {
        this.id_responsable = id_responsable;
    }

    public int getId_alumno() {
        return id_alumno;
    }

    public void setId_alumno(int id_alumno) {
        this.id_alumno = id_alumno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return nombre + " (" + parentesco + ")";
    }
}