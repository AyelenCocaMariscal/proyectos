package com.example.libreria.Controlador;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.libreria.Model.Libros;
//import com.example.libreria.RepoLibros.RepoLibros;
import com.example.libreria.Servicio.I_ServicioLibro;
//import com.example.libreria.Servicio.ServicioLibro;

//mport java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/libros")
//hacemos una inyeccion de dependencia atraves del constructor
//spring ve eel constuctor y busca un bean del tipo ServicioLibro
public class ControladorLibreria {
    /*private final ServicioLibro libroServicio;
    private final RepoLibros libroRepositorio;*/

    /*public ControladorLibreria(ServicioLibro libroServicio, RepoLibros libroRepositorio) {
        this.libroServicio = libroServicio;
        this.libroRepositorio = libroRepositorio;
    }
    @GetMapping("/{titulo}")
    public String DameLibro(@PathVariable String titulo){
        return libroServicio.buscalibroPorTitulo(titulo);
    }
    @GetMapping("/todos")
    public List<Libros> DameTodos(){
        return libroRepositorio.findAll();
    }
    @GetMapping("/id/{id}")
    public ResponseEntity<Libros>findById(@PathVariable long id){
        return libroRepositorio.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    //Línea 43 — .map(ResponseEntity::ok): si el Optional contiene un Libros, lo transforma en ResponseEntity.ok(libro) (respuesta HTTP 200 con el libro en el cuerpo).
    //Línea 44 — .orElse(ResponseEntity.notFound().build());: si el Optional está vacío, devuelve ResponseEntity.notFound().build() (respuesta HTTP 404 sin cuerpo) y cierra el método.
    
    @GetMapping("/clone")
    public String probarClone(){
        Libros libroOriginal = new Libros(1L, "Miguel de Cervantes", "El Quijote", LocalDate.of(1605, 1, 16));
        Libros libroClonado = libroOriginal.clone();
        libroClonado.setIdLibro(8);
        libroClonado.setTitulo("El Quijote Clonado");
        return "Libro Original: " + libroOriginal.toString() + " | Copia: " + libroClonado.toString();
    }*/

    private final I_ServicioLibro i_Servicio;

    public ControladorLibreria(I_ServicioLibro i_Servicio) {
        this.i_Servicio = i_Servicio;
    }
    @GetMapping("/todos")
    public List<Libros> listar(){
        return i_Servicio.obtenerTodos();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Libros> obtenerPorId(@PathVariable long id){
        Optional<Libros> libro = i_Servicio.obtenerPorId(id);
        return libro.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PostMapping
    public ResponseEntity<Libros> crear(@RequestBody Libros libro){
        i_Servicio.guardar(libro);
        return ResponseEntity.ok(libro);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable long id){
        i_Servicio.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }    
}
