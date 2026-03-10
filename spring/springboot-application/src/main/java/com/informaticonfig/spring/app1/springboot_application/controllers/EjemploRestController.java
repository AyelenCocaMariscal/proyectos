package com.informaticonfig.spring.app1.springboot_application.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.app1.springboot_application.models.Empleados;
import com.informaticonfig.spring.app1.springboot_application.models.dto.ClaseDTO;

import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


//spring inyecta el objeto model dentro de los controladores

@RestController //rescontroller suma las funcionalidades de controller y responsebody, formato json o xml
@RequestMapping("/api")

public class EjemploRestController {

    @GetMapping("/detalles_info2")
    //@RequestMapping(path ="/detalles_info2", method=RequestMethod.GET)
    
    // public Map<String, Object> detalles_info2() {
    //     Empleados empleado1 = new Empleados("juan", "perez", "calle falsa 123", "desarrollador", 30, 123456789, 1);
    //     Map<String, Object> respuesta = new HashMap<>();
    //     // respuesta.put("Titulo", "Servidor en línea");
    //     // respuesta.put("Servidor", "Informaticonfig");
    //     // respuesta.put("Ip", "192.168.1.1");
    //     respuesta.put("Empleado", "datos empleado");
    //     respuesta.put("informacion", empleado1);
    //     return respuesta;
    // }

    
//DTO: Data Transfer Object, almacena datos entre distintas capas.
//DTO -> proposito: transportar datos entre capas                             
//    -> uso: interfaz de usuario o API
//    -> relaciones: normalmennte no tienen relaciones complejas
//    -> framaework: no depende de JPA
//Entidad -> proposito: representar una tabla en la base de datos
//    -> uso: persistencia en la base de datos
//    -> relaciones: puede incluir relaciones entre entidades
//    -> framaework: generalmente incluye anotaciones de JPA como @Entity 
    public ClaseDTO detalles_info(){
        ClaseDTO usuario1 = new ClaseDTO();
        usuario1.setTitulo("Administrador");
        usuario1.setUsuario("Informaticonfig");
        return usuario1;
    } 
}
