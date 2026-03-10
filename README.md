# Foro-Hub-ALURA-LATAM

Este proyecto contiene una API REST de ejemplo construida con **Spring Boot**. La API gestiona recursos de "tópicos" y demuestra buenas prácticas como:

- Uso de verbos HTTP adecuados (GET, POST, PUT, DELETE).
- Respuestas con códigos HTTP correctos mediante `ResponseEntity`.
- DTOs para separar la capa de persistencia de la exposición de la API.
- Validaciones de entrada con `javax.validation`.
- Persistencia en base de datos H2 embebida.
- Seguridad básica con Spring Security y autenticación HTTP Basic.
- Código Java convencional sin dependencias como Lombok (getters/setters implementados manualmente).

## Endpoints disponibles

| Método | Ruta                | Descripción                          |
|--------|---------------------|--------------------------------------|
| POST   | `/api/topics`       | Crear un nuevo tópico                |
| GET    | `/api/topics`       | Listar todos los tópicos             |
| GET    | `/api/topics/{id}`  | Obtener un tópico por su ID          |
| PUT    | `/api/topics/{id}`  | Actualizar un tópico existente       |
| DELETE | `/api/topics/{id}`  | Eliminar un tópico                   |

> Todas las llamadas requieren autenticación básica (usuario: `user`, contraseña: `password`).

## Cómo ejecutar

1. Asegúrate de tener Java 17 y Maven instalados.
2. Ejecuta `mvn spring-boot:run` en la raíz del proyecto.
3. Accede a la consola H2 en `http://localhost:8080/h2-console` si necesitas inspeccionar los datos (usuario `sa`, password vacío).

## Notas de diseño

- Las entidades JPA no se exponen directamente; se usan DTOs (`TopicDTO`).
- La clase `TopicService` encapsula la lógica de negocio y convierte entre entidad y DTO.
- Un controlador global maneja errores de validación y devuelve un mapa de campos con mensajes.

## Pruebas

Incluye una prueba de integración (`TopicControllerTest`) que valida la creación y consulta de tópicos.

---
