package com.example.libreria.Util;

import org.springframework.stereotype.Component;

import com.example.libreria.Model.Libros;

@Component
public class ValidaLibros {
    public Libros libro;

    public boolean tituloValido(String titulo) {
        return libro.getTitulo() != null && !Boolean.parseBoolean(libro.getTitulo());
    }
}
