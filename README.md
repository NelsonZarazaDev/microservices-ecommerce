# Microservices Ecommerce 🛒

Arquitectura de referencia para un e-commerce distribuido, construida con Java, Spring Boot y Spring Cloud. El proyecto separa catálogo, inventario, órdenes y notificaciones, utilizando una base de datos adecuada para cada dominio.

![Java](https://img.shields.io/badge/Java-25-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1-6DB33F?logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-2025.1-6DB33F?logo=spring&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-47A248?logo=mongodb&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white)

> **Estado:** proyecto en evolución. Los servicios principales y la infraestructura de datos están creados; algunas integraciones y capacidades operativas continúan en desarrollo.

## Arquitectura

```mermaid
flowchart TD
    Client[Cliente] --> Product[Product Service :8080]
    Client --> Order[Order Service :8081]
    Order --> Inventory[Inventory Service :8082]
    Product --> Mongo[(MongoDB)]
    Inventory --> MySQL[(MySQL)]
    Order --> PostgreSQL[(PostgreSQL)]
```

La configuración compartida se gestiona mediante Spring Cloud Config y el repositorio incluye una base de Eureka para descubrimiento de servicios.

## Servicios

| Componente | Responsabilidad | Persistencia / tecnología | Puerto |
| --- | --- | --- | --- |
| `product-service` | Catálogo y operaciones de productos. | MongoDB | `8080` |
| `inventory-service` | Existencias y disponibilidad. | MySQL | `8082` |
| `order-service` | Creación y consulta de órdenes; comunicación con inventario. | PostgreSQL, WebClient | `8081` |
| `notification-service` | Base para notificaciones asíncronas y correo. | RabbitMQ, Spring Mail | En desarrollo |
| `config-server` | Configuración centralizada. | Spring Cloud Config | `8888` |
| `discovery-server` | Registro de servicios. | Eureka Server | `8761` |

## Características

- Separación de datos por dominio.
- APIs REST con validación y manejo global de errores.
- Mapeo entre entidades y DTO mediante MapStruct.
- Configuración centralizada con Spring Cloud Config.
- Comunicación entre órdenes e inventario mediante WebClient.
- Documentación OpenAPI en los servicios de negocio.
- Actuator para endpoints operativos.
- Infraestructura local reproducible con Docker Compose.
- Base para notificaciones con RabbitMQ y correo electrónico.

## Estructura del repositorio

```text
microservices-ecommerce/
├── config-data/          # Configuración compartida de los servicios
├── config-server/        # Spring Cloud Config Server
├── discovery-server/     # Eureka Server
├── product-service/      # Catálogo con MongoDB
├── inventory-service/    # Inventario con MySQL
├── order-service/        # Órdenes con PostgreSQL
├── notification-service/ # Notificaciones en evolución
├── DataBases/            # Recursos relacionados con datos
└── docker-compose.yml
```

## Ejecución local

### Requisitos

- Java 25.
- Docker y Docker Compose.
- Git.

### 1. Clonar el proyecto

```bash
git clone https://github.com/NelsonZarazaDev/microservices-ecommerce.git
cd microservices-ecommerce
```

### 2. Iniciar las bases de datos

```bash
docker compose up -d
```

Se iniciarán:

- MongoDB en `27017`.
- MySQL en `3306`.
- PostgreSQL en `5432`.

### 3. Configurar Spring Cloud Config

El Config Server espera un repositorio Git de configuración. Define las siguientes variables con credenciales de solo lectura o adapta la URI para utilizar tu propio repositorio:

| Variable | Uso |
| --- | --- |
| `GITHUB_USER` | Usuario para el repositorio de configuración. |
| `GITHUB_TOKEN` | Token de acceso de solo lectura. |

Nunca publiques contraseñas, tokens ni archivos `.env` con valores reales.

### 4. Iniciar la plataforma

Ejecuta cada componente en una terminal independiente:

```bash
cd discovery-server
./mvnw spring-boot:run
```

```bash
cd config-server
./mvnw spring-boot:run
```

Después inicia `product-service`, `inventory-service` y `order-service` con el mismo comando desde cada carpeta.

En Windows utiliza `mvnw.cmd spring-boot:run`.

## Documentación de las APIs

Con los servicios activos, Swagger UI se encuentra en:

- `http://localhost:8080/swagger-ui-custom.html`
- `http://localhost:8081/swagger-ui-custom.html`
- `http://localhost:8082/swagger-ui-custom.html`

## Próximos pasos

- Completar el flujo de notificaciones con RabbitMQ.
- Integrar plenamente el descubrimiento de servicios.
- Añadir API Gateway y tolerancia a fallos.
- Incorporar pruebas de integración con Testcontainers.
- Añadir observabilidad e integración continua.
- Externalizar todas las credenciales y limpiar artefactos locales del repositorio.

---

Proyecto desarrollado por [Nelson Mauricio Navarro Zaraza](https://github.com/NelsonZarazaDev).
