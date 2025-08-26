# MediPlus – Pruebas Automatizadas de APIs REST (Funcionalidad y Rendimiento)

Este proyecto valida funcional y parcialmente de seguridad (simulada) la API utilizando **REST Assured + TestNG** y realiza pruebas de rendimiento con **JMeter** usando la API pública **ReqRes** para CRUD y **httpbin** para pruebas de autenticación simulada.

> Fecha de generación del proyecto: 2025-08-21

## Tecnologías
- Java 11+
- Maven
- TestNG
- REST Assured
- Apache JMeter 5.6+

## Endpoints reales utilizados
- Base CRUD: `https://reqres.in/api`
  - GET usuario: `/users/{id}`
  - GET lista: `/users?page={n}`
  - POST crear usuario: `/users`
  - PUT actualizar: `/users/{id}`
  - DELETE eliminar: `/users/{id}`
  - Registro negativo: `/register` (simula errores 400 según payload)
- Seguridad (simulada): `https://httpbin.org/bearer`
  - Requiere header `Authorization: Bearer <token>`
  - Devuelve 200 si hay token, 401 si no/incorrecto

## Cómo ejecutar pruebas funcionales
1. Requisitos: Java 11+ y Maven.
2. Instalar dependencias y ejecutar pruebas:
   ```bash
   mvn clean test
   ```
3. Ver resultados en la consola y en `target/surefire-reports`.

## Cómo ejecutar pruebas de rendimiento (JMeter)
1. Instala Apache JMeter 5.6+.
2. Abre los `.jmx` en la carpeta `jmeter/`:
   - `get_massive.jmx`
   - `post_massive.jmx`
   - `get_post_combo.jmx`
3. Cada plan incluye **tres Thread Groups** (10, 50 y 100 usuarios; duración 60s).
4. Ejecuta y exporta resultados (CSV) para análisis posterior.

## Estructura
```
MediPlus-API-Testing/
├─ README.md
├─ pom.xml
├─ docs/
│  ├─ endpoints.md
│  ├─ casos_prueba.md
│  ├─ informe_final.md
│  └─ evidencias/
│     ├─ ejecucion_funcional.png
│     ├─ ejecucion_carga_tiempo.png
│     ├─ ejecucion_carga_throughput.png
│     └─ logs.txt
├─ jmeter/
│  ├─ get_massive.jmx
│  ├─ post_massive.jmx
│  └─ get_post_combo.jmx
└─ src/test/java/com/mediplus/tests/
   ├─ BaseTest.java
   ├─ GetEndpointsTest.java
   ├─ PostEndpointsTest.java
   ├─ PutEndpointTest.java
   ├─ DeleteEndpointTest.java
   ├─ NegativeTests.java
   └─ AuthSecurityTest.java
```

## Portafolio
- Sube este repo a GitHub.
- Incluye capturas de JMeter y resultados de `target/surefire-reports`.
- Añade conclusiones personales en `docs/informe_final.md`.

