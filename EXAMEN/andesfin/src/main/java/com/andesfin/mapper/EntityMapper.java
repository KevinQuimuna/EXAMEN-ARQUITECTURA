package com.andesfin.mapper;

import com.andesfin.dto.ProductoDTO;
import com.andesfin.dto.ProductoSeleccionadoDTO;
import com.andesfin.dto.SimulacionResumenDTO;
import com.andesfin.dto.SimulacionResponseDTO;
import com.andesfin.dto.UsuarioDTO;
import com.andesfin.entity.ProductoFinanciero;
import com.andesfin.entity.Simulacion;
import com.andesfin.entity.SimulacionProducto;
import com.andesfin.entity.Usuario;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EntityMapper {

    public UsuarioDTO toUsuarioDTO(Usuario usuario) {
        return UsuarioDTO.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .capitalDisponible(usuario.getCapitalDisponible())
                .build();
    }

    public Usuario toUsuarioEntity(UsuarioDTO dto) {
        return Usuario.builder()
                .id(dto.getId())
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                .capitalDisponible(dto.getCapitalDisponible())
                .build();
    }

    public ProductoDTO toProductoDTO(ProductoFinanciero producto) {
        return ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .costo(producto.getCosto())
                .porcentajeRetorno(producto.getPorcentajeRetorno())
                .activo(producto.getActivo())
                .build();
    }

    public ProductoFinanciero toProductoEntity(ProductoDTO dto) {
        return ProductoFinanciero.builder()
                .id(dto.getId())
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .costo(dto.getCosto())
                .porcentajeRetorno(dto.getPorcentajeRetorno())
                .activo(dto.getActivo())
                .build();
    }

    public SimulacionResponseDTO toSimulacionResponseDTO(Simulacion simulacion) {
        List<ProductoSeleccionadoDTO> productos = simulacion.getProductosSeleccionados().stream()
                .map(this::toProductoSeleccionadoDTO)
                .toList();

        return SimulacionResponseDTO.builder()
                .id(simulacion.getId())
                .usuarioId(simulacion.getUsuario().getId())
                .fechaSimulacion(simulacion.getFechaSimulacion())
                .capitalDisponible(simulacion.getCapitalDisponible())
                .productosSeleccionados(productos)
                .costoTotal(simulacion.getCostoTotal())
                .capitalRestante(simulacion.getCapitalRestante())
                .gananciaTotal(simulacion.getGananciaTotal())
                .retornoTotalPorcentaje(simulacion.getRetornoTotalPorcentaje())
                .eficienciaCapital(simulacion.getEficienciaCapital())
                .mensaje(simulacion.getMensaje())
                .build();
    }

    public SimulacionResumenDTO toSimulacionResumenDTO(Simulacion simulacion) {
        return SimulacionResumenDTO.builder()
                .id(simulacion.getId())
                .usuarioId(simulacion.getUsuario().getId())
                .fechaSimulacion(simulacion.getFechaSimulacion())
                .capitalDisponible(simulacion.getCapitalDisponible())
                .gananciaTotal(simulacion.getGananciaTotal())
                .cantidadProductos(simulacion.getProductosSeleccionados().size())
                .retornoPorcentaje(simulacion.getRetornoTotalPorcentaje())
                .build();
    }

    private ProductoSeleccionadoDTO toProductoSeleccionadoDTO(SimulacionProducto producto) {
        return ProductoSeleccionadoDTO.builder()
                .nombre(producto.getNombre())
                .precio(producto.getPrecio())
                .porcentajeGanancia(producto.getPorcentajeGanancia())
                .gananciaEsperada(producto.getGananciaEsperada())
                .build();
    }
}
