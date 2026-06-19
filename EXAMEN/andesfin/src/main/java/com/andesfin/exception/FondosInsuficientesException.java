package com.andesfin.exception;

import com.andesfin.dto.FondosInsuficientesDTO;
import lombok.Getter;

@Getter
public class FondosInsuficientesException extends RuntimeException {

    private final FondosInsuficientesDTO detalle;

    public FondosInsuficientesException(FondosInsuficientesDTO detalle) {
        super(detalle.getError());
        this.detalle = detalle;
    }
}
