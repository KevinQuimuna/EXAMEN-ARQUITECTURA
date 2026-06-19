package com.andesfin.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulacionResponseDTO {

    private UUID id;
    private UUID usuarioId;
    private Instant fechaSimulacion;
    private BigDecimal capitalDisponible;
    private List<ProductoSeleccionadoDTO> productosSeleccionados;
    private BigDecimal costoTotal;
    private BigDecimal capitalRestante;
    private BigDecimal gananciaTotal;
    private BigDecimal retornoTotalPorcentaje;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private BigDecimal eficienciaCapital;
    private String mensaje;
}
