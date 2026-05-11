/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.upd.edu.ec.clases;

/**
 *
 * @author Caloo
 */
public class Usuario extends Persona {

    private String correo;

    public Usuario() {
    }

    public Usuario(String correo, String nombre, String CI, String telefono, String direccion) {
        super(nombre, CI, telefono, direccion);
        this.correo = correo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void solicitarPrestamo(Libro unLibro) {
        System.out.println("El usuario " + super.getNombre() + " está solicitando el libro: " + unLibro.getTitulo());
    }

    @Override
    public String toString() {
        String res = super.toString();
        res += "Su correo es: " + correo;
        return res;
    }

}
