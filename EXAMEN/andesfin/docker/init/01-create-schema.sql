-- ============================================================
-- AndesFin - Script 1: Creación de tablas
-- Se ejecuta automáticamente al levantar PostgreSQL con Docker
-- ============================================================

CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Tabla: usuarios
CREATE TABLE usuarios (
    id                  UUID            PRIMARY KEY DEFAULT gen_random_uuid(),
    nombre              VARCHAR(150)    NOT NULL,
    email               VARCHAR(200)    NOT NULL UNIQUE,
    capital_disponible  DECIMAL(10, 2)  NOT NULL
);

-- Tabla: productos_financieros
CREATE TABLE productos_financieros (
    id                  UUID            PRIMARY KEY DEFAULT gen_random_uuid(),
    nombre              VARCHAR(200)    NOT NULL,
    descripcion         TEXT,
    costo               DECIMAL(10, 2)  NOT NULL,
    porcentaje_retorno  DECIMAL(5, 2)   NOT NULL,
    activo              BOOLEAN         NOT NULL DEFAULT TRUE
);

-- Tabla: simulaciones
CREATE TABLE simulaciones (
    id                          UUID            PRIMARY KEY DEFAULT gen_random_uuid(),
    usuario_id                  UUID            NOT NULL REFERENCES usuarios(id),
    fecha_simulacion            TIMESTAMP       NOT NULL,
    capital_disponible          DECIMAL(10, 2)  NOT NULL,
    costo_total                 DECIMAL(10, 2)  NOT NULL,
    capital_restante            DECIMAL(10, 2)  NOT NULL,
    ganancia_total              DECIMAL(10, 2)  NOT NULL,
    retorno_total_porcentaje    DECIMAL(5, 2)   NOT NULL,
    eficiencia_capital          DECIMAL(5, 2),
    mensaje                     TEXT
);

-- Tabla: simulacion_productos (detalle de productos seleccionados)
CREATE TABLE simulacion_productos (
    id                  UUID            PRIMARY KEY DEFAULT gen_random_uuid(),
    simulacion_id       UUID            NOT NULL REFERENCES simulaciones(id) ON DELETE CASCADE,
    nombre              VARCHAR(200)    NOT NULL,
    precio              DECIMAL(10, 2)  NOT NULL,
    porcentaje_ganancia DECIMAL(5, 2)   NOT NULL,
    ganancia_esperada   DECIMAL(10, 2)  NOT NULL
);

CREATE INDEX idx_simulaciones_usuario ON simulaciones(usuario_id);
CREATE INDEX idx_simulacion_productos_simulacion ON simulacion_productos(simulacion_id);
