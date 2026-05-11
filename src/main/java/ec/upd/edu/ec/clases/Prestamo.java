/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.upd.edu.ec.clases;

import java.time.LocalDate;

/**
 *
 * @author Caloo
 */
public class Prestamo {

    private LocalDate fechaEntrega;
    private LocalDate fechaMax;
    private Libro elLibro;
    private Bibliotecario elBibliotecario;
    private Usuario elUsuario;
    private Multa multa;

    public Prestamo() {
    }

    public Prestamo(LocalDate fechaEntrega, LocalDate fechaMax, Libro elLibro, Bibliotecario elBibliotecario, Usuario elUsuario) {
        this.fechaEntrega = fechaEntrega;
        this.fechaMax = fechaMax;
        this.elLibro = elLibro;
        this.elBibliotecario = elBibliotecario;
        this.elUsuario = elUsuario;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public LocalDate getFechaMax() {
        return fechaMax;
    }

    public void setFechaMax(LocalDate fechaMax) {
        this.fechaMax = fechaMax;
    }

    public Libro getElLibro() {
        return elLibro;
    }

    public void setElLibro(Libro elLibro) {
        this.elLibro = elLibro;
    }

    public Bibliotecario getElBibliotecario() {
        return elBibliotecario;
    }

    public void setElBibliotecario(Bibliotecario elBibliotecario) {
        this.elBibliotecario = elBibliotecario;
    }

    public Usuario getElUsuario() {
        return elUsuario;
    }

    public void setElUsuario(Usuario elUsuario) {
        this.elUsuario = elUsuario;
    }

    public Multa getMulta() {
        return multa;
    }

    public void setMulta(Multa multa) {
        this.multa = multa;
    }

    public void generarMulta(int idMulta, int diasRetraso, double valorTotal, String estado) {
        this.multa = new Multa(idMulta, diasRetraso, valorTotal, estado);
    }

    public void generarComprobante() {
        System.out.println("\n COMPROBANTE DE PAGO");
        System.out.println("---------------------------------");
        System.out.println("Libro: " + elLibro.getTitulo());
        System.out.println("Usuario: " + elUsuario.getNombre());
        System.out.println("Fecha Máxima: " + fechaMax);
        System.out.println("---------------------------------");

        if (this.multa != null) {
            System.out.println("Tiene una Multa pendiente: " + multa.getEstado() + " por $" + multa.getValorTotal());
        }
        System.out.println("---------------------------------");
    }

    @Override
    public String toString() {
        return "Prestamo{" + "fechaEntrega=" + fechaEntrega + ", fechaMax=" + fechaMax + ", elLibro=" + elLibro + ", elBibliotecario=" + elBibliotecario + ", elUsuario=" + elUsuario + ", multa=" + multa + '}';
    }

}
