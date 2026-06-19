package com.andesfin.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "simulacion_productos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulacionProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "simulacion_id", nullable = false)
    private Simulacion simulacion;

    @Column(nullable = false, length = 200)
    private String nombre;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "porcentaje_ganancia", nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentajeGanancia;

    @Column(name = "ganancia_esperada", nullable = false, precision = 10, scale = 2)
    private BigDecimal gananciaEsperada;
}
