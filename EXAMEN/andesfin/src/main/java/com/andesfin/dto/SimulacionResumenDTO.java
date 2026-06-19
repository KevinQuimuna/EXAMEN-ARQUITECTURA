package com.andesfin.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulacionResumenDTO {

    private UUID id;
    private UUID usuarioId;
    private Instant fechaSimulacion;
    private BigDecimal capitalDisponible;
    private BigDecimal gananciaTotal;
    private Integer cantidadProductos;
    private BigDecimal retornoPorcentaje;
}
