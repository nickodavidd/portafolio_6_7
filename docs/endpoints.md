# Tabla de Endpoints (ReqRes + httpbin)

| Recurso | Método | Endpoint | Ejemplo | Auth |
|---|---|---|---|---|
| Usuario (listar) | GET | /users?page={n} | /users?page=2 | No |
| Usuario (detalle) | GET | /users/{id} | /users/2 | No |
| Crear usuario | POST | /users | /users | No |
| Actualizar usuario | PUT | /users/{id} | /users/2 | No |
| Eliminar usuario | DELETE | /users/{id} | /users/2 | No |
| Registro (negativo) | POST | /register | /register | No |
| Seguridad (bearer) | GET | https://httpbin.org/bearer | https://httpbin.org/bearer | Sí (sim.) |
