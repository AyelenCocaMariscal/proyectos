package com.hibernate.ferreteria;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.hibernate.ferreteria.Entity.Articulos;
import com.hibernate.ferreteria.Repositorio.Repo_Articulos;

@SpringBootApplication
public class FerreteriaApplication implements CommandLineRunner {

	@Autowired
	private Repo_Articulos repositorio;

	public static void main(String[] args) {
		SpringApplication.run(FerreteriaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Aplicación de Ferretería iniciada correctamente.");
		List<Articulos> articulos = repositorio.findAll();
		articulos.stream().forEach(System.out::println);

	}

}
