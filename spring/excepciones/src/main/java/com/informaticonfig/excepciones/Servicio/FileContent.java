package com.informaticonfig.excepciones.Servicio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;

@Service
public class FileContent {

    public String LecturaArchivo(String ruta) {
        try{
            Path V_ruta = Paths.get(ruta);
            return Files.readString(V_ruta);
        }catch (IOException ERROR) {
            throw new RuntimeException("Error: no se pudo leer el archivo" + ERROR.getMessage(),  ERROR);
        }
    }
}