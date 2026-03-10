package com.informaticonfig.excepciones.Contolador;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/divide")
public class Operaciones {
    @GetMapping
    public String Divide(@RequestParam String numero) {
        //try{
            int valor = Integer.parseInt(numero);
            int resultado = 20 / valor;
            return "El resultado de la division es: " + resultado;
        /* }catch (NumberFormatException ERROR) {
            return "Error: el valor proporcionado ('"+ numero +" ')no es un numero .";
        }catch (ArithmeticException ERROR) {
            return "ERROR: no se puede dividir entre 0.";
        }*/
    }
    

}

@RestController
class ObjetoNulo {
    @GetMapping("valornulo")
    public String nulo(){
        String valorNulo = null;
        return "Valor nulo en la variable.";
    }
    
}
