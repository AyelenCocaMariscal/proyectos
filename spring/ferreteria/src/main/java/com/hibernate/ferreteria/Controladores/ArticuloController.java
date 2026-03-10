package com.hibernate.ferreteria.Controladores;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.hibernate.ferreteria.DTOs.ArticulosDTO;
import com.hibernate.ferreteria.Servicios.ArticuloService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {

    @Autowired
    private  ArticuloService servicio;

    @GetMapping
    public List<ArticulosDTO> listar() {
        return servicio.serv_consulta();
    }
    @GetMapping("/{id}")
    public ArticulosDTO buscaId(@PathVariable Long id) {
        return servicio.serv_buscaId(id);
    }
    
    @PostMapping
    public ArticulosDTO insertaArticulo(@RequestBody ArticulosDTO dto){
        return servicio.serv_insertaArticulo(dto);
    }
    
    @PutMapping("/{id}")
    public ArticulosDTO actulizaArticulo(@PathVariable Long id, @RequestBody ArticulosDTO dto){
        return servicio.serv_Actualiza(id, dto);
    }

    @DeleteMapping("/{id}")
    public String eliminaArticulo(@PathVariable Long id){
        return servicio.eliminaArticulos(id);
    }
}
