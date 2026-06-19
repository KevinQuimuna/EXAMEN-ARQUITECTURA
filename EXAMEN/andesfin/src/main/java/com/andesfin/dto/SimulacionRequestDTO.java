package com.andesfin.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulacionRequestDTO {

    @NotNull(message = "El usuario_id es obligatorio")
    private UUID usuarioId;

    @NotNull(message = "El capital_disponible es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El capital debe ser mayor o igual a cero")
    private BigDecimal capitalDisponible;

    @NotEmpty(message = "Debe incluir al menos un producto")
    @Valid
    private List<ProductoCandidatoDTO> productos;
}
