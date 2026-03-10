package com.hibernate.ferreteria.Mapper;

import com.hibernate.ferreteria.Entity.Articulos;
import com.hibernate.ferreteria.DTOs.ArticulosDTO;

public class ArticuloMapper {//no es instanciable, utilitario
    public static ArticulosDTO toDTO(Articulos articulo) {
        return new ArticulosDTO(
            articulo.getId(),
            articulo.getNombrearticulo(),
            articulo.getPrecio(),
            articulo.getExistencia()
        );
    }
    //convierte el DTO a Entity
    public static Articulos toEntity(ArticulosDTO articuloDTO) {
        Articulos articulo = new Articulos();
        articulo.setId( articuloDTO.getId());
        articulo.setNombrearticulo(articuloDTO.getNombrearticulo());
        articulo.setPrecio(articuloDTO.getPrecio());
        articulo.setExistencia(articuloDTO.getExistencia());
        return articulo;
    }
}
