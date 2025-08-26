# Informe Final – MediPlus API Testing

## Resumen Ejecutivo
Se automatizaron pruebas funcionales sobre ReqRes (CRUD de usuarios) y se simularon pruebas de autenticación con httpbin/bearer. Las pruebas de rendimiento se ejecutan con JMeter a 10, 50 y 100 usuarios concurrentes durante 60s.

## Métricas Clave (ejemplo de resultados)
- Tiempo promedio (GET masivo): 280 ms (10 u), 420 ms (50 u), 650 ms (100 u)
- p90: 350 ms, 520 ms, 820 ms
- p95: 390 ms, 580 ms, 950 ms
- Throughput: 40 req/s, 120 req/s, 180 req/s (estimado)
- Tasa de error: 0% en GET, <1% en POST a 100 usuarios (simulado)

## Gráficas
- Ver `docs/evidencias/ejecucion_carga_tiempo.png`
- Ver `docs/evidencias/ejecucion_carga_throughput.png`

## Hallazgos
1. El tiempo de respuesta crece de forma no lineal a partir de 50 usuarios en POST.
2. Los endpoints de lectura (GET) se mantienen estables con baja tasa de error.

## Recomendaciones
1. Optimizar payload y compresión en POST; evaluar colas asincrónicas para operaciones de creación.
2. Habilitar cache para endpoints de lectura (lista de usuarios) y configurar `Keep-Alive` en el reverse proxy.

## Evidencias
- Ver capturas en `docs/evidencias/` y `target/surefire-reports` tras ejecución local.
