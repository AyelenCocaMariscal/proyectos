package com.todocodeacademy.PruebaTecSupermercado.Service;

import java.util.List;

import com.todocodeacademy.PruebaTecSupermercado.DTO.VentaDTO;

public interface IVentaService {

    List<VentaDTO> traerVentas();
    VentaDTO crearVenta(VentaDTO ventaDto);
    VentaDTO actualizarVenta(Long id, VentaDTO ventaDto);
    void eliminarVenta(Long id);
}
