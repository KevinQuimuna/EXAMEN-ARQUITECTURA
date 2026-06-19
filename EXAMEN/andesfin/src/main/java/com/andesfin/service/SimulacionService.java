package com.andesfin.service;

import com.andesfin.dto.FondosInsuficientesDTO;
import com.andesfin.dto.SimulacionRequestDTO;
import com.andesfin.dto.SimulacionResponseDTO;
import com.andesfin.dto.SimulacionResumenDTO;
import com.andesfin.entity.Simulacion;
import com.andesfin.entity.SimulacionProducto;
import com.andesfin.entity.Usuario;
import com.andesfin.exception.FondosInsuficientesException;
import com.andesfin.mapper.EntityMapper;
import com.andesfin.repository.SimulacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SimulacionService {

    private final SimulacionRepository simulacionRepository;
    private final UsuarioService usuarioService;
    private final EntityMapper entityMapper;
    private final OptimizacionInversionService optimizacionService = new OptimizacionInversionService();

    @Transactional
    public SimulacionResponseDTO realizarSimulacion(SimulacionRequestDTO request) {
        Usuario usuario = usuarioService.buscarEntidad(request.getUsuarioId());
        BigDecimal capital = request.getCapitalDisponible();

        OptimizacionInversionService.ResultadoOptimizacion resultado =
                optimizacionService.optimizar(capital, request.getProductos());

        if (resultado.isFondosInsuficientes()) {
            throw new FondosInsuficientesException(FondosInsuficientesDTO.builder()
                    .error("Fondos insuficientes")
                    .detalle(String.format(
                            "El capital disponible ($%s) es insuficiente para adquirir cualquier producto de la lista.",
                            capital))
                    .capitalDisponible(capital)
                    .productoMasBarato(resultado.getProductoMasBarato())
                    .diferenciaNecesaria(resultado.getDiferenciaNecesaria())
                    .recomendacion("Aumente su capital o consulte productos con menor inversión mínima.")
                    .build());
        }

        Simulacion simulacion = Simulacion.builder()
                .usuario(usuario)
                .fechaSimulacion(Instant.now())
                .capitalDisponible(capital)
                .costoTotal(resultado.getCostoTotal())
                .capitalRestante(resultado.getCapitalRestante())
                .gananciaTotal(resultado.getGananciaTotal())
                .retornoTotalPorcentaje(resultado.getRetornoTotalPorcentaje())
                .eficienciaCapital(resultado.getEficienciaCapital().compareTo(new BigDecimal("90.00")) >= 0
                        ? resultado.getEficienciaCapital() : null)
                .mensaje(resultado.getMensaje())
                .build();

        resultado.getProductosSeleccionados().forEach(producto -> {
            SimulacionProducto detalle = SimulacionProducto.builder()
                    .nombre(producto.getNombre())
                    .precio(producto.getPrecio())
                    .porcentajeGanancia(producto.getPorcentajeGanancia())
                    .gananciaEsperada(producto.getGananciaEsperada())
                    .build();
            simulacion.addProducto(detalle);
        });

        Simulacion guardada = simulacionRepository.save(simulacion);
        return entityMapper.toSimulacionResponseDTO(guardada);
    }

    public List<SimulacionResumenDTO> listarPorUsuario(UUID usuarioId) {
        usuarioService.buscarEntidad(usuarioId);
        return simulacionRepository.findByUsuario_IdOrderByFechaSimulacionDesc(usuarioId).stream()
                .map(entityMapper::toSimulacionResumenDTO)
                .toList();
    }
}
