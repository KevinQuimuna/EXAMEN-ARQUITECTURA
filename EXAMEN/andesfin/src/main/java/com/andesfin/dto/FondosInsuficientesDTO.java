package com.andesfin.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FondosInsuficientesDTO {

    private String error;
    private String detalle;
    private BigDecimal capitalDisponible;
    private BigDecimal productoMasBarato;
    private BigDecimal diferenciaNecesaria;
    private String recomendacion;
}
