package com.hibernate.ferreteria.Servicios;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hibernate.ferreteria.DTOs.ArticulosDTO;
import com.hibernate.ferreteria.Entity.Articulos;
import com.hibernate.ferreteria.Mapper.ArticuloMapper;
import com.hibernate.ferreteria.Repositorio.Repo_Articulos;

@Service
public class ArticuloService {

    @Autowired
    private Repo_Articulos repositorio;
    public List<ArticulosDTO> serv_consulta() {
        //return (List<Articulos>)repositorio.findAll();
        return repositorio.findAll().stream().map(ArticuloMapper::toDTO)
                .collect(Collectors.toList());
    }
    public ArticulosDTO serv_buscaId(Long id) {
        Articulos articuloporId = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Articulo no encontrado con id: " + id));
        return ArticuloMapper.toDTO(articuloporId);
    }
    public ArticulosDTO serv_insertaArticulo(ArticulosDTO dto){
        Articulos articulo = ArticuloMapper.toEntity(dto);
        Articulos insertado = repositorio.save(articulo);
        return ArticuloMapper.toDTO(insertado);
    }

    public ArticulosDTO serv_Actualiza ( Long id, ArticulosDTO dto){
        Optional<Articulos> existe = repositorio.findById(id);
        if (existe.isPresent()){
            Articulos articulo = existe.get();
            articulo.setNombrearticulo(dto.getNombrearticulo());
            articulo.setPrecio(dto.getPrecio());
            articulo.setExistencia(dto.getExistencia());

            Articulos actualizado = repositorio.save(articulo);
            return ArticuloMapper.toDTO(actualizado);
        } else {
            throw new RuntimeException("Articulo no encontrado con id: " + id);
        }
    }

    public String eliminaArticulos (Long id){
        if(repositorio.existsById(id)){
            repositorio.deleteById(id);
            return "Articulo eliminado con exito";
        } else {
            return "El articulo: "+ id +" no existe";
        }
    }
}
