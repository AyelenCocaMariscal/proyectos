package com.hibernate.ferreteria.Repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hibernate.ferreteria.Entity.Articulos;

//es una capa de acceso alos datos que se encarga de interactuar con la base de datos para realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre la entidad Articulos.
public interface Repo_Articulos extends JpaRepository<Articulos, Long> {
    

}
