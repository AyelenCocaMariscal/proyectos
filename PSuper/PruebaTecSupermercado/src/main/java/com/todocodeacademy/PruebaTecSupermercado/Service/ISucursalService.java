package com.todocodeacademy.PruebaTecSupermercado.Service;

import java.util.List;

import com.todocodeacademy.PruebaTecSupermercado.DTO.SucursalDTO;

public interface ISucursalService {

    List<SucursalDTO> traerSucursales();
    SucursalDTO crearSucursal(SucursalDTO sucursalDto);
    SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto);
    void eliminarSucursal(Long id);
    
}
