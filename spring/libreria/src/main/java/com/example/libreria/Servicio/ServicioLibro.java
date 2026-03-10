package com.example.libreria.Servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.libreria.Model.Libros;
import com.example.libreria.RepoLibros.I_RepoLibros;

@Service //servicio que tiene la logica de negocio, el sistema lo va a gestinar como un bean
public class ServicioLibro  implements I_ServicioLibro {

    /*public String buscaLibro(String titulo){
        if ("El quijote".equalsIgnoreCase(titulo)) {
            return "Libro encontrado";
        }else {
            return "Libro no encontrado";
        }
    }*/
    private final I_RepoLibros I_repo;
    
    @Autowired
    public ServicioLibro(I_RepoLibros I_repo) {
        this.I_repo = I_repo;
    }

    @Override
    public List<Libros> obtenerTodos() {
        return I_repo.findAll();
    }
    @Override
    public Optional<Libros> obtenerPorId(long idLibro) {
        return I_repo.findById(idLibro);
    }
    @Override
    public Libros guardar(Libros libro) {
        I_repo.save(libro);
        return libro;
    }
    @Override
    public void eliminarPorId(long idLibro) {
        I_repo.deleteById(idLibro);
    }
    @Override
    public String buscalibroPorTitulo(String titulo) {
        boolean encontrado = I_repo.findAll().stream()
                .anyMatch(libros -> libros.getTitulo()
                !=null && libros.getTitulo().equalsIgnoreCase(titulo));
        return encontrado ? "Libro encontrado" : "Libro no encontrado";
    }
}

//un Bean es inmutable 'Thread safe'
//una interfaz de servicio, se define las operaciones de la capa de negocio que usara el controlador