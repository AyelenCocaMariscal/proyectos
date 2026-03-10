package com.example.libreria.Servicio;

import java.util.List;
import java.util.Optional;

import com.example.libreria.Model.Libros;

public interface I_ServicioLibro {

    List<Libros> obtenerTodos();
    Optional<Libros> obtenerPorId(long idLibro);
    Libros guardar(Libros libro);
    void eliminarPorId(long idLibro);
    String buscalibroPorTitulo(String titulo);

}
