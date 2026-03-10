package com.todocodeacademy.PruebaTecSupermercado.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todocodeacademy.PruebaTecSupermercado.DTO.SucursalDTO;
import com.todocodeacademy.PruebaTecSupermercado.Exception.NotFoundException;
import com.todocodeacademy.PruebaTecSupermercado.Mapper.Mapper;
import com.todocodeacademy.PruebaTecSupermercado.Model.Sucursal;
import com.todocodeacademy.PruebaTecSupermercado.Repository.SucursalRepository;

@Service

public class SucursalServise implements ISucursalService {
    @Autowired
    private SucursalRepository repo;

    @Override
    public List<SucursalDTO> traerSucursales() {
        return repo.findAll()
            .stream()
            .map(Mapper::toDTO)
            .toList();
    }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursalDto) {
        Sucursal suc = Sucursal.builder()
            .nombre(sucursalDto.getNombre())
            .direccion(sucursalDto.getDireccion())
            .build();
        
            return Mapper.toDTO(repo.save(suc));
    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto) {
        Sucursal suc = repo.findById(id)
                        .orElseThrow(() -> new NotFoundException("Sucursal no encontrada con id: " + id));
        suc.setNombre(sucursalDto.getNombre());
        suc.setDireccion(sucursalDto.getDireccion());
        
        return Mapper.toDTO(repo.save(suc));
    }

    @Override
    public void eliminarSucursal(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Sucursal no encontrada con id: " + id);
        }
        repo.deleteById(id);
    }

}
