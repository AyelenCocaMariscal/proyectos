package com.todocodeacademy.PruebaTecSupermercado.Service;

import java.util.List;

import com.todocodeacademy.PruebaTecSupermercado.DTO.ProductoDTO;

public interface IProductoService {

    List<ProductoDTO> traerProductos();
    ProductoDTO crearProducto(ProductoDTO productoDto);
    ProductoDTO actualizarProducto(Long id, ProductoDTO productoDto);
    void eliminarProducto(Long id);

}
