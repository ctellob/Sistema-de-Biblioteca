/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.upd.edu.ec.clases;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Caloo
 */
public class Libro {

    private String ISBN;
    private String titulo;
    private String genero;
    private boolean estadoDisponible;
    private List<Autor> autores;

    public Libro() {
        autores = new ArrayList<>();
    }

    public Libro(String ISBN, String titulo, String genero, boolean estadoDisponible) {
        this.ISBN = ISBN;
        this.titulo = titulo;
        this.genero = genero;
        this.estadoDisponible = estadoDisponible;
        autores = new ArrayList<>();
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public boolean isEstadoDisponible() {
        return estadoDisponible;
    }

    public void setEstadoDisponible(boolean estadoDisponible) {
        this.estadoDisponible = estadoDisponible;
    }

    public void agregarAutor(Autor autor) {
        autores.add(autor);
    }

    public void actualizarEstadoDisponible() {
        this.estadoDisponible = !this.estadoDisponible;
    }

    @Override
    public String toString() {
        return "Libro{" + "ISBN=" + ISBN + ", titulo=" + titulo + ", genero=" + genero + ", estadoDisponible=" + estadoDisponible + '}';
    }

}
