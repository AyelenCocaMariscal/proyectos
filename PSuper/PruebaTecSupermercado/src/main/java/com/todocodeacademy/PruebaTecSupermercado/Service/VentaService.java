package com.todocodeacademy.PruebaTecSupermercado.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todocodeacademy.PruebaTecSupermercado.DTO.DetalleVentaDTO;
import com.todocodeacademy.PruebaTecSupermercado.DTO.VentaDTO;
import com.todocodeacademy.PruebaTecSupermercado.Exception.NotFoundException;
import com.todocodeacademy.PruebaTecSupermercado.Mapper.Mapper;
import com.todocodeacademy.PruebaTecSupermercado.Model.DetalleVenta;
import com.todocodeacademy.PruebaTecSupermercado.Model.Producto;
import com.todocodeacademy.PruebaTecSupermercado.Model.Sucursal;
import com.todocodeacademy.PruebaTecSupermercado.Model.Venta;
import com.todocodeacademy.PruebaTecSupermercado.Repository.ProductoRepository;
import com.todocodeacademy.PruebaTecSupermercado.Repository.SucursalRepository;
import com.todocodeacademy.PruebaTecSupermercado.Repository.VentaRepository;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private VentaRepository ventaRepo;
    @Autowired
    private ProductoRepository productoRepo;
    @Autowired
    private SucursalRepository sucursalRepo;

    @Override
    public List<VentaDTO> traerVentas() {
        List<Venta> ventas = ventaRepo.findAll();
        List<VentaDTO> ventasDto = new ArrayList<>();

        VentaDTO dto;
        for (Venta v : ventas) {
            dto = Mapper.toDTO(v);
            ventasDto.add(dto);
        }
        return ventasDto;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDto) {
        if (ventaDto == null) throw new RuntimeException("VentaDTO es null");
        if (ventaDto.getIdSucursal() == null) throw new RuntimeException("Debe indicar la sucursal");
        if (ventaDto.getDetalle() == null || ventaDto.getDetalle().isEmpty())
            throw new RuntimeException("Debe incluir al menos un producto");

        //Buscar la sucursal
        Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal()).orElse(null);
        if (suc == null) throw new NotFoundException("Sucursal no encontrada con id: " + ventaDto.getIdSucursal());

        //Crear la venta
        Venta vent = new Venta();
        vent.setFecha(ventaDto.getFecha());
        vent.setEstado(ventaDto.getEstado());
        vent.setSucursal(suc);
        vent.setTotalVenta(ventaDto.getTotal()); 

        //Lista de detalles
        // Aca estan los productos
        List<DetalleVenta> detalles = new ArrayList<>();
        Double totalCalculado = 0.0;

        for(DetalleVentaDTO detDTO : ventaDto.getDetalle()) {
            //Busca producto por id (tu detDTO usa id como id de producto)
            Producto p = productoRepo.findByNombre(detDTO.getNombreProducto()).orElse(null);
            if (p==null) {
                throw new RuntimeException("Producto no encontrado con id: " + detDTO.getNombreProducto());
            }
            //Crear detalle
            DetalleVenta detalleVent = new DetalleVenta();
            detalleVent.setProducto(p);
            detalleVent.setPrecio(detDTO.getPrecio());
            detalleVent.setCantProducto(detDTO.getCantProducto());
            detalleVent.setVenta(vent); //Asociar con la venta
            
            detalles.add(detalleVent);
            totalCalculado = totalCalculado + (detDTO.getPrecio()*detDTO.getCantProducto());

        }
        //seteamos la lista de detalle venta
        vent.setDetalle(detalles);

        //guardamos en la db
        vent = ventaRepo.save(vent);

        //mappeo de salida
        VentaDTO ventaSalida = Mapper.toDTO(vent);
        return ventaSalida;
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDto) {
        Venta v = ventaRepo.findById(id).orElse(null);
        if ( v == null) {    throw new RuntimeException("venta no encontrada con id: " + id);    }
        if (ventaDto.getFecha() != null) {
            v.setFecha(ventaDto.getFecha());
        }
        if (ventaDto.getEstado() != null) {
            v.setEstado(ventaDto.getEstado());
        }
        if (ventaDto.getTotal() != null) {
            v.setTotalVenta(ventaDto.getTotal());
        }
        if (ventaDto.getIdSucursal() != null) {
            Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal()).orElse(null);
            if (suc == null) {
                throw new NotFoundException("Sucursal no encontrada con id: " + ventaDto.getIdSucursal());
            }
            v.setSucursal(suc);
        }
        
        VentaDTO ventaSalida = Mapper.toDTO(v);
        return ventaSalida;
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta v = ventaRepo.findById(id).orElse(null);
        if ( v == null) {    throw new RuntimeException("venta no encontrada con id: " + id);    }
        ventaRepo.delete(v);
    }

}
