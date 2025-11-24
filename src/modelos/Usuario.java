/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author sout
 */
public class Usuario {
    protected String nombreUsuario;
    protected String correo;
    protected String contraseña;
    protected String tipo; // "cliente", "ilustrador", "admin", "usuario_nuevo"
    protected boolean estatus = true; // true = activo, false = inhabilitado

    public Usuario(String nombreUsuario, String correo, String contraseña, String tipo) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.contraseña = contraseña;
        this.tipo = "nuevo_usuario";
    }
    
    public Usuario(String nombreUsuario, String correo, String contraseña) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.contraseña = contraseña;
        this.tipo = "usuario_nuevo"; // Todos los usuarios inician con este tipo
    }

    // getters y setters
    public String getNombreUsuario() { return nombreUsuario; }
    public String getCorreo() { return correo; }
    public String getContraseña() { return contraseña; }
    public String getTipo() { return tipo; }
    public boolean isActivo() { return estatus; }
    public void setEstatus(boolean estatus) { this.estatus = estatus; }
    public void setContraseña(String nueva) { this.contraseña = nueva; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
