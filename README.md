## Resumen
`RestaurantesService` es una API REST en Java (Spring Boot, Maven) que expone recursos de reservas y se consume desde el portal **Ristorino**. La aplicación se conecta a una base de datos relacional (ej. Microsoft SQL Server) para persistencia.

## Características
- Endpoints REST para gestionar reservas.
- DTOs y capa de servicio/repository con Spring Data JPA.
- Pensado para ser consumido por el frontend/portal `Ristorino`.

## Requisitos
- Java 11+ o Java 17 (según la versión del proyecto).
- Maven 3.6+.
- Base de datos compatible (ej. Microsoft SQL Server) accesible desde la máquina donde corre la API.
- Dependencia JDBC para el RDBMS (ej. `com.microsoft.sqlserver:mssql-jdbc` en `pom.xml`).

## Configuración
Editar `src/main/resources/application.properties` (o usar variables de entorno).

Asegurarse de ajustar `databaseName`, `username` y `password`.

## Ejecutar localmente

Con Maven:
- Compilar: `mvn clean package`
- Ejecutar: `mvn spring-boot:run`
O ejecutar la clase `com.restaurantes.restaurantesservice.RestaurantesServiceApplication` desde IntelliJ IDEA.

Servidor por defecto: `http://localhost:8080`
