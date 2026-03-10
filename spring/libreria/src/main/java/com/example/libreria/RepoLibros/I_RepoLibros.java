package com.example.libreria.RepoLibros;
import com.example.libreria.Model.Libros;

import java.util.List;
import java.util.Optional;

public interface I_RepoLibros {
    List<Libros> findAll();
    Optional<Libros> findById(long idLibro);
    void save(Libros libro);
    void deleteById(long idLibro);
}
