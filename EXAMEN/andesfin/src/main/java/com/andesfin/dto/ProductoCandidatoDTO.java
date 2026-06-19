package com.andesfin.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoCandidatoDTO {

    @NotBlank(message = "El nombre del producto es obligatorio")
    private String nombre;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El precio debe ser mayor o igual a cero")
    private BigDecimal precio;

    @NotNull(message = "El porcentaje_ganancia es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El porcentaje de ganancia debe ser mayor o igual a cero")
    private BigDecimal porcentajeGanancia;
}
