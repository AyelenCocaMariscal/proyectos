package com.informaticonfig.spring.app1.springboot_application.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.informaticonfig.spring.app1.springboot_application.models.Empleados;


@Controller
public class EjemploController {

    @GetMapping("/detalles_info")

    public String info(Model model) {
        Empleados empleado1 = new Empleados("juan", "perez", " calle 123", "desarrollador", 30, 123456789, 1);
        // model.addAttribute("Titulo", "Servidor en línea");
        // model.addAttribute("Servidor", "Informaticonfig");
        // model.addAttribute("Ip", "192.168.1.1");
        
        model.addAttribute("empleado", empleado1);

        return "detalles_info";
    }

    @ModelAttribute("Empleados")
    //esta lista va estar disponible en todas las vistas del controller
    public List<Empleados> ListaEMpleados(){
        return Arrays.asList(
            new Empleados("luis", "martinez", "calle 321", "tester", 25, 321654987, 2),
            new Empleados("maria", "lopez", " avenida 456", "analista", 28, 987654321, 3),
            new Empleados("carlos", "gomez", " boulevard 789", "gerente", 35, 456789123, 4)
        );
    }
    
}
