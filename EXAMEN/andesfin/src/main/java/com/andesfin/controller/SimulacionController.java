package com.andesfin.controller;

import com.andesfin.dto.SimulacionRequestDTO;
import com.andesfin.dto.SimulacionResponseDTO;
import com.andesfin.dto.SimulacionResumenDTO;
import com.andesfin.service.SimulacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/simulaciones")
@RequiredArgsConstructor
public class SimulacionController {

    private final SimulacionService simulacionService;

    @PostMapping
    public ResponseEntity<SimulacionResponseDTO> realizarSimulacion(
            @Valid @RequestBody SimulacionRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(simulacionService.realizarSimulacion(request));
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<SimulacionResumenDTO>> listarSimulacionesPorUsuario(
            @PathVariable UUID usuarioId) {
        return ResponseEntity.ok(simulacionService.listarPorUsuario(usuarioId));
    }
}
