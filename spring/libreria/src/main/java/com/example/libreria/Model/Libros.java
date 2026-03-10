package com.example.libreria.Model;

import java.time.LocalDate;

public class Libros implements Cloneable{
    private long idLibro;
    private String autor;
    private String titulo;
    private LocalDate fechaPublicacion;
    
    public Libros(long idLibro, String autor, String titulo, LocalDate fechaPublicacion) {
        this.idLibro = idLibro;
        this.autor = autor;
        this.titulo = titulo;
        this.fechaPublicacion = fechaPublicacion;
    }
    public long getIdLibro() {
        return idLibro;
    }


    public void setIdLibro(long idLibro) {
        this.idLibro = idLibro;
    }


    public String getAutor() {
        return autor;
    }


    public void setAutor(String autor) {
        this.autor = autor;
    }


    public String getTitulo() {
        return titulo;
    }


    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }


    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    @Override
    public Libros clone() {
        try {
            return (Libros) super.clone();
        } catch (CloneNotSupportedException ERROR) {
            throw new AssertionError(); // Esto no debería ocurrir
        }
    }
    @Override
    public String toString() {
        return "Libros{" +
                "idLibro=" + idLibro +
                ", autor='" + autor + '\'' +
                ", titulo='" + titulo + '\'' +
                ", fechaPublicacion=" + fechaPublicacion +
                '}';
    }
    public void remove() {
        // Método de marcador de posición para eliminar el libro
    }   
}


