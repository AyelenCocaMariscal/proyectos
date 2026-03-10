package com.todocodeacademy.PruebaTecSupermercado.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todocodeacademy.PruebaTecSupermercado.DTO.ProductoDTO;
import com.todocodeacademy.PruebaTecSupermercado.Exception.NotFoundException;
import com.todocodeacademy.PruebaTecSupermercado.Mapper.Mapper;
import com.todocodeacademy.PruebaTecSupermercado.Model.Producto;
import com.todocodeacademy.PruebaTecSupermercado.Repository.ProductoRepository;

@Service
public class ProductoService implements IProductoService {

    @Autowired
    private ProductoRepository repo;

    @Override
    public List<ProductoDTO> traerProductos() {
        return repo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDto) {

    Producto prod = Producto.builder()
        .nombre(productoDto.getNombre())
        .precio(productoDto.getPrecio())
        .categoria(productoDto.getCategoria())
        .cantidad(productoDto.getCantidad())
        .build();
    return Mapper.toDTO( repo.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDto) {
        //vamos a buscar si existe el producto
        Producto prod = repo.findById(id)
            .orElseThrow(() -> new NotFoundException("Producto no encontrado con id: " + id));
        prod.setNombre(productoDto.getNombre());
        prod.setCategoria(productoDto.getCategoria());
        prod.setCantidad(productoDto.getCantidad());
        prod.setPrecio(productoDto.getPrecio());

        return Mapper.toDTO(repo.save(prod));
    }

    @Override
    public void eliminarProducto(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Producto a eliminar no encontrado con id: " + id);
        }
        repo.deleteById(id);
    }

}
