-- ============================================================
-- AndesFin - Script 2: Datos iniciales
-- Se ejecuta automáticamente después de crear las tablas
-- Mínimo 5 usuarios y 8 productos financieros (requerimiento del documento)
-- ============================================================

-- 5 usuarios de ejemplo
INSERT INTO usuarios (id, nombre, email, capital_disponible) VALUES
    ('a1b2c3d4-e5f6-7890-abcd-ef1234567890', 'Juan Pérez',      'juan.perez@email.com',       5000.00),
    ('b2c3d4e5-f6a7-8901-bcde-f23456789012', 'María García',    'maria.garcia@email.com',     8000.00),
    ('c3d4e5f6-a7b8-9012-cdef-345678901234', 'Carlos Mendoza',  'carlos.mendoza@email.com',   2500.00),
    ('d4e5f6a7-b8c9-0123-defa-456789012345', 'Ana Torres',      'ana.torres@email.com',       4000.00),
    ('e5f6a7b8-c9d0-1234-efab-567890123456', 'Luis Ramírez',    'luis.ramirez@email.com',     1500.00);

-- 9 productos financieros de ejemplo (mínimo requerido: 8)
INSERT INTO productos_financieros (id, nombre, descripcion, costo, porcentaje_retorno, activo) VALUES
    ('11111111-1111-1111-1111-111111111101', 'Fondo Acciones Tech',    'Fondo de inversión en acciones tecnológicas',                    1000.00, 8.50,  TRUE),
    ('11111111-1111-1111-1111-111111111102', 'Bonos Corporativos AAA', 'Bonos corporativos de alta calificación crediticia',              500.00, 5.25,  TRUE),
    ('11111111-1111-1111-1111-111111111103', 'ETF Global',             'Fondo cotizado con exposición internacional diversificada',      1500.00, 12.00, TRUE),
    ('11111111-1111-1111-1111-111111111104', 'Fondo de Dividendos',    'Fondo enfocado en empresas con dividendos estables',              800.00, 6.75,  TRUE),
    ('11111111-1111-1111-1111-111111111105', 'Bonos del Tesoro',       'Bonos soberanos de corto plazo',                                 1200.00, 4.50,  TRUE),
    ('11111111-1111-1111-1111-111111111106', 'Cuenta de Ahorro',       'Producto de bajo riesgo con liquidez inmediata',                      0.00, 1.50,  TRUE),
    ('11111111-1111-1111-1111-111111111107', 'Fondo Conservador',      'Portafolio de renta fija de bajo riesgo',                           600.00, 3.25,  TRUE),
    ('11111111-1111-1111-1111-111111111108', 'Fondo Premium',          'Fondo exclusivo de alto rendimiento',                              3000.00, 15.00, TRUE),
    ('11111111-1111-1111-1111-111111111109', 'Acciones Blue Chip',     'Acciones de empresas consolidadas del mercado',                    1200.00, 9.50,  TRUE);
