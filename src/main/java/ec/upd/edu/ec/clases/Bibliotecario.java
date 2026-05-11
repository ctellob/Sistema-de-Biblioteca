/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.upd.edu.ec.clases;

/**
 *
 * @author Caloo
 */
public class Bibliotecario extends Persona {

    private String idEmpleado;
    private double sueldo;

    public Bibliotecario() {
    }

    public Bibliotecario(String idEmpleado, double sueldo, String nombre, String CI, String telefono, String direccion) {
        super(nombre, CI, telefono, direccion);
        this.idEmpleado = idEmpleado;
        this.sueldo = sueldo;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public void registrarLibro() {
        System.out.println("El bibliotecario " + super.getNombre() + " está ingresando un nuevo libro al sistema.");
    }

    public void registrarPrestamo(Usuario unUsuario, Libro unLibro) {
        System.out.println("Registrando préstamo del libro '" + unLibro.getTitulo() + "' para el usuario " + unUsuario.getNombre());
    }

    @Override
    public String toString() {
        String res = super.toString();
        res += "Su id de Empleado es: " + idEmpleado + " y su sueldo es de: " + sueldo;
        return res;
    }

}
