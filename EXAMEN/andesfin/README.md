Nueva simulación 1 — Usuario con poco capital, varios productos baratos
POST http://localhost:8085/simulaciones
json{
  "usuario_id": "e5f6a7b8-c9d0-1234-efab-567890123456",
  "capital_disponible": 1500.00,
  "productos": [
    { "nombre": "Bonos Corporativos AAA", "precio": 500.00, "porcentaje_ganancia": 5.25 },
    { "nombre": "Fondo de Dividendos", "precio": 800.00, "porcentaje_ganancia": 6.75 },
    { "nombre": "Fondo Conservador", "precio": 600.00, "porcentaje_ganancia": 3.25 },
    { "nombre": "Cuenta de Ahorro", "precio": 0.00, "porcentaje_ganancia": 1.50 }
  ]
}
Calcula tú mismo antes de mandarlo (para verificar el resultado):

Bonos AAA: $500 → ganancia $26.25
Fondo Dividendos: $800 → ganancia $54.00
Fondo Conservador: $600 → ganancia $19.50
Cuenta Ahorro: $0 → ganancia $0.00

Con $1,500: la mejor combinación debería ser Fondo de Dividendos + Bonos AAA = $1,300, ganancia $80.25 (deja $200 sin usar). Verifica si tu API te da ese resultado.
Nueva simulación 2 — Usuario con capital alto, combinación distinta
POST http://localhost:8085/simulaciones
json{
  "usuario_id": "d4e5f6a7-b8c9-0123-defa-456789012345",
  "capital_disponible": 5000.00,
  "productos": [
    { "nombre": "Fondo Premium", "precio": 3000.00, "porcentaje_ganancia": 15.00 },
    { "nombre": "Acciones Blue Chip", "precio": 1200.00, "porcentaje_ganancia": 9.50 },
    { "nombre": "ETF Global", "precio": 1500.00, "porcentaje_ganancia": 12.00 },
    { "nombre": "Bonos del Tesoro", "precio": 1200.00, "porcentaje_ganancia": 4.50 }
  ]
}
Cálculo:

Fondo Premium: $3,000 → ganancia $450.00
Acciones Blue Chip: $1,200 → ganancia $114.00
ETF Global: $1,500 → ganancia $180.00
Bonos Tesoro: $1,200 → ganancia $54.00

Con $5,000: la mejor combinación es Fondo Premium + Acciones Blue Chip = $4,200, ganancia $564.00. Otra opción válida: Fondo Premium + ETF Global = $4,500, ganancia $630.00 — esta última es mejor. Verifica cuál te devuelve tu API (debería ser la de mayor ganancia: $630.00 con Fondo Premium + ETF Global).
Nueva simulación 3 — Capital muy ajustado (probar borde)
POST http://localhost:8085/simulaciones
json{
  "usuario_id": "c3d4e5f6-a7b8-9012-cdef-345678901234",
  "capital_disponible": 2500.00,
  "productos": [
    { "nombre": "ETF Global", "precio": 1500.00, "porcentaje_ganancia": 12.00 },
    { "nombre": "Fondo Acciones Tech", "precio": 1000.00, "porcentaje_ganancia": 8.50 },
    { "nombre": "Fondo de Dividendos", "precio": 800.00, "porcentaje_ganancia": 6.75 }
  ]
}
Cálculo: ETF Global + Fondo Acciones Tech = $2,500 (exacto), ganancia $265.00 — usa el 100% del capital.
Después, consulta el historial actualizado
GET http://localhost:8085/simulaciones/e5f6a7b8-c9d0-1234-efab-567890123456
GET http://localhost:8085/simulaciones/d4e5f6a7-b8c9-0123-defa-456789012345
Esto te confirma que cada simulación nueva quedó persistida correctamente y aparece en el historial de ese usuario, que es justo lo que pide el PDF sobre "transparencia, auditoría y repetibilidad".