# Productos API (Spring Boot)

API REST para la gestión de productos. Expone operaciones CRUD, filtrado por categoría y actualización de stock. Incluye validaciones, manejo global de errores y documentación OpenAPI/Swagger UI.

## Características
- Endpoints REST bajo ` /api/productos` (listar, obtener, crear, actualizar, borrar y actualizar stock).
- DTOs con validaciones (Jakarta Validation) y respuestas tipadas.
- Manejo global de excepciones con `@ControllerAdvice`.
- Persistencia con JPA + H2 en memoria para desarrollo.
- Documentación interactiva con Swagger UI (`/docs`).

## Arquitectura (capas)
- Controller: orquesta la entrada/salida HTTP (`ProductoController`).
- Service: encapsula reglas y casos de uso (`ProductoService`).
- Repository: acceso a datos con Spring Data JPA (`ProductoRepository`).
- Domain/Model: entidades y enum (`Producto`, `Categoria`).
- Exception/DTO: clases de error y contratos de entrada/salida.

## Tecnologías utilizadas
- Java 21
- Spring Boot 3.5.x (Web, Validation, Data JPA, DevTools)
- Springdoc OpenAPI 2.8.x (Swagger UI)
- Base de datos: H2 (en memoria) con consola en `/h2-console`
- Build: Maven Wrapper (`mvnw`)
- Lombok (para reducir boilerplate)

## Configuración y ejecución
Requisitos: JDK 21.

1) Compilar
```
./mvnw -U clean package
```

2) Ejecutar (jar)
```
java -jar target/productos-api-0.0.1-SNAPSHOT.jar
```

3) Ejecutar (modo desarrollo)
```
./mvnw spring-boot:run
```

- Si el puerto 8080 está ocupado, puedes usar otro temporalmente:
```
./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```
- Permanente: agrega `server.port=8081` en `src/main/resources/application.properties`.

## Endpoints principales
Base URL: `http://localhost:8080`

- GET `/api/productos` — Listar todos
- GET `/api/productos/{id}` — Obtener por ID
- GET `/api/productos/categoria/{categoria}` — Filtrar por categoría (`ALIMENTOS`, `ELECTRONICA`, etc.)
- POST `/api/productos` — Crear
- PUT `/api/productos/{id}` — Actualizar completo
- PATCH `/api/productos/{id}/stock` — Actualizar stock
- DELETE `/api/productos/{id}` — Eliminar

Ejemplos rápidos (curl):
```
# Listar
curl http://localhost:8080/api/productos

# Crear
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Mouse",
    "descripcion": "Mouse óptico",
    "precio": 7999.99,
    "stock": 10,
    "categoria": "ELECTRONICA"
  }'

# Actualizar stock
curl -X PATCH http://localhost:8080/api/productos/1/stock \
  -H "Content-Type: application/json" \
  -d '{"stock": 25}'
```

## Base de datos
- H2 en memoria: `jdbc:h2:mem:productosdb`
- Consola H2: `http://localhost:8080/h2-console` (usuario `sa`, sin contraseña)
- Estrategia DDL: `spring.jpa.hibernate.ddl-auto=create` (solo para desarrollo)

## Documentación (OpenAPI/Swagger)
- JSON: `http://localhost:8080/api-docs`
- UI: `http://localhost:8080/docs`

## Aprendizajes y buenas prácticas
- Alineación de versiones: mantener Spring Boot y librerías (springdoc) compatibles evita errores `NoSuchMethodError` y conflictos de auto-configuración.
- Diagnóstico de arranque: leer logs de `APPLICATION FAILED TO START` y usar `dependency:tree` para detectar choques de dependencias.
- Gestión de puertos: cómo resolver conflictos del 8080 (liberar proceso o configurar `server.port`).
- Diseño por capas y DTOs: separación Controller/Service/Repository, validaciones y mapeos DTO ↔ entidad.
- Observabilidad del dev: habilitar Swagger UI y consola H2 para acelerar pruebas locales.

---
Este proyecto sirve como base simple para APIs REST con Spring Boot, incorporando documentación, validaciones y manejo de errores desde el inicio.

