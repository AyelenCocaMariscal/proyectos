package com.todocodeacademy.PruebaTecSupermercado.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todocodeacademy.PruebaTecSupermercado.Model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    //Buscar producto por nombre
    Optional<Producto> findByNombre(String nombre);
}
