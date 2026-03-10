package com.informaticonfig.excepciones.Controladores;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.excepciones.Servicio.FileContent;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

    
@RestController
@RequestMapping("/archivo")

public class ArchivoController {

    private final FileContent V_contenido;
    public ArchivoController(FileContent contenido) {
        this.V_contenido = contenido;
    }
    @GetMapping("/lectura")
    public ResponseEntity <String> lectura(@RequestParam String ruta) {
        try {
            String elArchivo = V_contenido.LecturaArchivo(ruta);
            return ResponseEntity.ok(elArchivo);
        } catch (RuntimeException ERROR) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR) .body("Error al leer el archivo: " + ERROR);
        }
    }
    
}
