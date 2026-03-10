package com.informaticonfig.spring.app1.springboot_application.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.app1.springboot_application.models.Empleados;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/variable")
public class PathVariableController {
    
    @Value("${config.usuario}")  //inyecta el valor de application.properties
    private String usuario;
    @Value("${config.mensaje}")
    private String mensaje;
    @Value("${config.codigo}")
    private int codigo;
    @Value("${config.valores}")
    private String[] valores;
    

    @GetMapping("/pagina1/{mensaje}") //ruta variable
    public ParametroDTO pagina1(@PathVariable String mensaje) {
        ParametroDTO parametro1 = new ParametroDTO();
        parametro1.setInformacion(mensaje);
        return parametro1;
    }
    
    @PostMapping("/solicitud")        
    public Empleados creaEmple(@RequestBody Empleados empleado1) {
        //logica para guardar el empleado en la base de datos
        return empleado1;
    }

    @GetMapping("/valores")
    public Map<String, Object> values() {
        Map<String, Object> json = new HashMap<>();
        json.put("Usuario", usuario);
        json.put("Mensaje", mensaje);
        json.put("Codigo", codigo);
        json.put("Valores", valores);
        return json;
    }
}
