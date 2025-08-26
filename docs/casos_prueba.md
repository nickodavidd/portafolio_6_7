# Casos de Prueba – Funcionalidad y Seguridad

## Funcionalidad (ReqRes)
1. GET lista de usuarios (página 2) => 200, tiempo < 2s, body contiene `data`.
2. GET usuario id=2 => 200, `data.id=2`.
3. POST crear usuario => 201, body contiene `id` y `createdAt`.
4. POST agendar (simulado: crear usuario con payload distinto) => 201.
5. PUT actualizar usuario id=2 => 200, body contiene `updatedAt`.
6. DELETE eliminar usuario id=2 => 204.

### Negativas
7. GET usuario id=9999 => 404.
8. POST registro sin password => 400 (endpoint `/register`).

## Seguridad (Simulada con httpbin/bearer)
9. GET /bearer con `Authorization: Bearer VALID_TOKEN` => 200.
10. GET /bearer sin Authorization => 401.
11. GET /bearer con token malformado => 401.
12. GET /bearer con esquema distinto (Token XXX) => 401.

> Nota: la API ReqRes no requiere autenticación; se utiliza httpbin para simular chequeos de autenticación.
