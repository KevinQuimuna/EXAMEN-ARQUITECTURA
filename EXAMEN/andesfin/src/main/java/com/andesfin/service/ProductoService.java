package com.andesfin.service;

import com.andesfin.dto.ProductoDTO;
import com.andesfin.entity.ProductoFinanciero;
import com.andesfin.exception.ResourceNotFoundException;
import com.andesfin.mapper.EntityMapper;
import com.andesfin.repository.ProductoFinancieroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductoService {

    private final ProductoFinancieroRepository productoRepository;
    private final EntityMapper entityMapper;

    public List<ProductoDTO> listarActivos() {
        return productoRepository.findByActivoTrue().stream()
                .map(entityMapper::toProductoDTO)
                .toList();
    }

    public List<ProductoDTO> listarTodos() {
        return productoRepository.findAll().stream()
                .map(entityMapper::toProductoDTO)
                .toList();
    }

    public ProductoDTO obtenerPorId(UUID id) {
        return entityMapper.toProductoDTO(buscarEntidad(id));
    }

    @Transactional
    public ProductoDTO crear(ProductoDTO dto) {
        ProductoFinanciero producto = entityMapper.toProductoEntity(dto);
        producto.setId(null);
        return entityMapper.toProductoDTO(productoRepository.save(producto));
    }

    @Transactional
    public ProductoDTO actualizar(UUID id, ProductoDTO dto) {
        ProductoFinanciero existente = buscarEntidad(id);
        existente.setNombre(dto.getNombre());
        existente.setDescripcion(dto.getDescripcion());
        existente.setCosto(dto.getCosto());
        existente.setPorcentajeRetorno(dto.getPorcentajeRetorno());
        existente.setActivo(dto.getActivo());
        return entityMapper.toProductoDTO(productoRepository.save(existente));
    }

    @Transactional
    public void eliminar(UUID id) {
        if (!productoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }

    private ProductoFinanciero buscarEntidad(UUID id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
    }
}
