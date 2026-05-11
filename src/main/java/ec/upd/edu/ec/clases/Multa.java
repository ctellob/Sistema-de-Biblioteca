/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.upd.edu.ec.clases;

/**
 *
 * @author Caloo
 */
public class Multa {

    private int idMulta;
    private int diasRetraso;
    private double valorTotal;
    private String estado;

    public Multa() {
    }

    public Multa(int idMulta, int diasRetraso, double valorTotal, String estado) {
        this.idMulta = idMulta;
        this.diasRetraso = diasRetraso;
        this.valorTotal = valorTotal;
        this.estado = estado;
    }

    public int getIdMulta() {
        return idMulta;
    }

    public void setIdMulta(int idMulta) {
        this.idMulta = idMulta;
    }

    public int getDiasRetraso() {
        return diasRetraso;
    }

    public void setDiasRetraso(int diasRetraso) {
        this.diasRetraso = diasRetraso;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void calcularValor(double precioDia) {
        this.valorTotal = this.diasRetraso * precioDia;
    }

    public void pagarMulta() {
        this.estado = "Multa Pagada";
        this.valorTotal = 0.0;
    }

    @Override
    public String toString() {
        return "Multa{" + "idMulta=" + idMulta + ", diasRetraso=" + diasRetraso + ", valorTotal=" + valorTotal + ", estado=" + estado + '}';
    }

}
