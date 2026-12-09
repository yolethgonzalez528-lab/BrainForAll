package modelo;

import java.util.Date;

public class Usuario {

    private int id_usuario;
    private String username;
    private String email;
    private String password;
    private Date fecha_registro;
    private String rol;

    public Usuario() {
        super();
    }

    public Usuario(int id_usuario, String username, String email,
                   String password, Date fecha_registro, String rol) {
        this.id_usuario = id_usuario;
        this.username = username;
        this.email = email;
        this.password = password;
        this.fecha_registro = fecha_registro;
        this.rol = rol;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(Date fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return username;
    }
}