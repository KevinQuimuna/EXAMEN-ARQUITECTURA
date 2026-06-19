package com.andesfin.service;

import com.andesfin.dto.ProductoCandidatoDTO;
import com.andesfin.dto.ProductoSeleccionadoDTO;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OptimizacionInversionService {

    private static final int ESCALA = 2;
    private static final int ESCALA_PORCENTAJE = 2;
    private static final BigDecimal CIEN = new BigDecimal("100");
    private static final BigDecimal UMBRAL_RETORNO_MINIMO = new BigDecimal("5.00");
    private static final BigDecimal UMBRAL_EFICIENCIA_ALTA = new BigDecimal("90.00");

    public ResultadoOptimizacion optimizar(BigDecimal capitalDisponible, List<ProductoCandidatoDTO> productos) {
        List<ProductoCandidatoDTO> viables = productos.stream()
                .filter(p -> p.getPrecio().compareTo(capitalDisponible) <= 0)
                .sorted(Comparator.comparing(ProductoCandidatoDTO::getPrecio))
                .toList();

        if (viables.isEmpty()) {
            BigDecimal masBarato = productos.stream()
                    .map(ProductoCandidatoDTO::getPrecio)
                    .filter(p -> p.compareTo(BigDecimal.ZERO) > 0)
                    .min(BigDecimal::compareTo)
                    .orElse(BigDecimal.ZERO);

            return ResultadoOptimizacion.builder()
                    .fondosInsuficientes(true)
                    .productoMasBarato(masBarato)
                    .diferenciaNecesaria(masBarato.subtract(capitalDisponible).max(BigDecimal.ZERO))
                    .build();
        }

        int n = viables.size();
        int capacidad = capitalDisponible.multiply(CIEN).intValue();

        int[][] dp = new int[n + 1][capacidad + 1];

        for (int i = 1; i <= n; i++) {
            ProductoCandidatoDTO producto = viables.get(i - 1);
            int peso = producto.getPrecio().multiply(CIEN).intValue();
            int valor = calcularGanancia(producto).multiply(CIEN).intValue();

            for (int w = 0; w <= capacidad; w++) {
                dp[i][w] = dp[i - 1][w];
                if (peso <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - peso] + valor);
                }
            }
        }

        List<ProductoCandidatoDTO> seleccionados = new ArrayList<>();
        int w = capacidad;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                ProductoCandidatoDTO producto = viables.get(i - 1);
                seleccionados.add(0, producto);
                w -= producto.getPrecio().multiply(CIEN).intValue();
            }
        }

        List<ProductoSeleccionadoDTO> detalle = seleccionados.stream()
                .map(this::toProductoSeleccionado)
                .toList();

        BigDecimal costoTotal = detalle.stream()
                .map(ProductoSeleccionadoDTO::getPrecio)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal gananciaTotal = detalle.stream()
                .map(ProductoSeleccionadoDTO::getGananciaEsperada)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal capitalRestante = capitalDisponible.subtract(costoTotal);
        BigDecimal eficiencia = calcularPorcentaje(costoTotal, capitalDisponible);
        BigDecimal retornoTotal = calcularRetornoTotal(gananciaTotal, costoTotal, capitalDisponible, eficiencia);
        String mensaje = determinarMensaje(retornoTotal, eficiencia);

        return ResultadoOptimizacion.builder()
                .fondosInsuficientes(false)
                .productosSeleccionados(detalle)
                .costoTotal(costoTotal)
                .capitalRestante(capitalRestante)
                .gananciaTotal(gananciaTotal)
                .retornoTotalPorcentaje(retornoTotal)
                .eficienciaCapital(eficiencia)
                .mensaje(mensaje)
                .build();
    }

    private BigDecimal calcularGanancia(ProductoCandidatoDTO producto) {
        return producto.getPrecio()
                .multiply(producto.getPorcentajeGanancia())
                .divide(CIEN, ESCALA, RoundingMode.HALF_UP);
    }

    private ProductoSeleccionadoDTO toProductoSeleccionado(ProductoCandidatoDTO producto) {
        return ProductoSeleccionadoDTO.builder()
                .nombre(producto.getNombre())
                .precio(producto.getPrecio())
                .porcentajeGanancia(producto.getPorcentajeGanancia())
                .gananciaEsperada(calcularGanancia(producto))
                .build();
    }

    private BigDecimal calcularPorcentaje(BigDecimal parte, BigDecimal total) {
        if (total.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO.setScale(ESCALA_PORCENTAJE, RoundingMode.HALF_UP);
        }
        return parte.multiply(CIEN)
                .divide(total, ESCALA_PORCENTAJE, RoundingMode.HALF_UP);
    }

    private BigDecimal calcularRetornoTotal(BigDecimal ganancia, BigDecimal costoTotal,
                                            BigDecimal capitalDisponible, BigDecimal eficiencia) {
        if (eficiencia.compareTo(UMBRAL_EFICIENCIA_ALTA) >= 0) {
            return calcularPorcentaje(ganancia, capitalDisponible);
        }
        if (costoTotal.compareTo(BigDecimal.ZERO) > 0) {
            return calcularPorcentaje(ganancia, costoTotal);
        }
        return BigDecimal.ZERO.setScale(ESCALA_PORCENTAJE, RoundingMode.HALF_UP);
    }

    private String determinarMensaje(BigDecimal retornoTotal, BigDecimal eficiencia) {
        if (eficiencia.compareTo(UMBRAL_EFICIENCIA_ALTA) >= 0) {
            return String.format(
                    "Simulación óptima con alta eficiencia de capital (%.0f%% utilizado)",
                    eficiencia.doubleValue()
            );
        }
        if (retornoTotal.compareTo(UMBRAL_RETORNO_MINIMO) < 0) {
            return "Simulación con ganancias mínimas. Considere aumentar capital para mejores opciones.";
        }
        return "Simulación exitosa con ganancias óptimas";
    }

    @Getter
    @Builder
    public static class ResultadoOptimizacion {
        private boolean fondosInsuficientes;
        private List<ProductoSeleccionadoDTO> productosSeleccionados;
        private BigDecimal costoTotal;
        private BigDecimal capitalRestante;
        private BigDecimal gananciaTotal;
        private BigDecimal retornoTotalPorcentaje;
        private BigDecimal eficienciaCapital;
        private String mensaje;
        private BigDecimal productoMasBarato;
        private BigDecimal diferenciaNecesaria;
    }
}
