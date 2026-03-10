package com.todocodeacademy.PruebaTecSupermercado.Mapper;

import java.util.stream.Collectors;

import com.todocodeacademy.PruebaTecSupermercado.DTO.DetalleVentaDTO;
import com.todocodeacademy.PruebaTecSupermercado.DTO.ProductoDTO;
import com.todocodeacademy.PruebaTecSupermercado.DTO.SucursalDTO;
import com.todocodeacademy.PruebaTecSupermercado.DTO.VentaDTO;
import com.todocodeacademy.PruebaTecSupermercado.Model.Producto;
import com.todocodeacademy.PruebaTecSupermercado.Model.Sucursal;
import com.todocodeacademy.PruebaTecSupermercado.Model.Venta;


public class Mapper {

    //Mapeo de Producto a ProductoDTO y viceversa
    public static ProductoDTO toDTO(Producto p){
        if (p == null) {    return null;    }

        return ProductoDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .precio(p.getPrecio())
                .categoria(p.getCategoria())
                .cantidad(p.getCantidad())
                .build();
    }

    //Mapeo de Venta a VentaDTO y viceversa
    public static VentaDTO toDTO(Venta venta){
        if (venta == null) {    return null;    }

        var detalle = venta.getDetalle().stream().map(det ->
            DetalleVentaDTO.builder()
                    .id(det.getProducto().getId())
                    .nombreProducto(det.getProducto().getNombre())
                    .cantProducto(det.getCantProducto())
                    .precio(det.getPrecio())
                    .subtotal(det.getPrecio() * det.getCantProducto())
                    .build()
    ).collect(Collectors.toList());

        var total = detalle.stream()
            .map( DetalleVentaDTO::getSubtotal )
            .reduce(0.0, Double::sum );

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .idSucursal(venta.getSucursal().getId())
                .estado(venta.getEstado())
                .detalle(detalle)
                .total(total)
                .build();
    }

    //Mapeo de Sucursal a SucursalDTO y viceversa
    public static SucursalDTO toDTO(Sucursal s){
        if (s == null) {    return null;    }

        return SucursalDTO.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();
    }
}
