package com.hibernate.ferreteria.Repositorio;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hibernate.ferreteria.Entity.Usuario;

public interface Repo_Usuarios extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsuario(String usuario);
}
