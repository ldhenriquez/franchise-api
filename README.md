# Franchise API (Spring Boot + WebFlux + Reactive MongoDB)

Implementa la prueba de backend (Accenture) con:
- **Programación reactiva** (Spring WebFlux + Reactive MongoDB)
- **Clean Architecture** (Domain / Application / Infrastructure / API)
- **Unit tests** (JUnit 5 + Mockito + Reactor StepVerifier)
- **Docker** (Dockerfile + docker-compose)
- **IaC** (Terraform opcional para aprovisionar MongoDB Atlas)

> Requisitos del enunciado: endpoints para franquicias, sucursales y productos, actualización de stock, eliminación de producto y consulta del producto con mayor stock por sucursal para una franquicia puntual.

---

## Stack
- Java 17
- Spring Boot 3.2.x
- Spring WebFlux (reactivo)
- MongoDB (reactivo)
- Swagger UI

---

## Ejecución local (sin Docker)

1) Levanta MongoDB (ejemplo con Docker):
```bash
docker run --name franchise-mongo -p 27017:27017 -d mongo:7
```

2) Ejecuta la API:
```bash
./mvnw spring-boot:run (o mvn spring-boot:run)
```

La app usa por defecto:
- `MONGODB_URI=mongodb://localhost:27017/franchise_db`

Swagger:
- http://localhost:8080/swagger-ui.html

Health:
- http://localhost:8080/actuator/health

---

## Ejecución con Docker Compose (recomendado)

```bash
docker compose up --build
```

- API: http://localhost:8080
- Mongo: localhost:27017

---

## Tests

- **Sin Docker**

```bash
./mvnw test (o mvn test)
```
- **Con Docker**

```bash
docker run --rm -v "$PWD":/app -w /app maven:3.9-eclipse-temurin-17 mvn test
```

---

## Endpoints

### 1) Crear franquicia
`POST /api/franchises`

Body:
```json
{ "name": "Mi Franquicia" }
```

### 2) Agregar sucursal a franquicia
`POST /api/franchises/{franchiseId}/branches`

Body:
```json
{ "name": "Sucursal Centro" }
```

### 3) Agregar producto a sucursal
`POST /api/branches/{branchId}/products`

Body:
```json
{ "name": "Producto A", "stock": 10 }
```

### 4) Eliminar producto de una sucursal
`DELETE /api/branches/{branchId}/products/{productId}`

### 5) Modificar stock de un producto
`PATCH /api/products/{productId}/stock`

Body:
```json
{ "stock": 25 }
```

### 6) Consultar producto con mayor stock por sucursal para una franquicia
`GET /api/franchises/{franchiseId}/max-stock-products`

Respuesta (lista):
```json
[
  {
    "branchId": "...",
    "branchName": "Sucursal Centro",
    "productId": "...",
    "productName": "Producto A",
    "stock": 25
  }
]
```

> Nota: si una sucursal no tiene productos, no aparece en la respuesta.

---

## Puntos extra implementados

- `PATCH /api/franchises/{franchiseId}/name` (renombrar franquicia)
- `PATCH /api/branches/{branchId}/name` (renombrar sucursal)
- `PATCH /api/products/{productId}/name` (renombrar producto)

---

## IaC (Terraform para MongoDB Atlas)

Ver: `terraform/mongodbatlas/README.md`

Este módulo crea (opcional):
- Proyecto en Atlas
- Cluster
- Usuario de BD
- IP Access List

Luego puedes configurar `MONGODB_URI` con el connection string generado.
