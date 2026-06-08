# API Fintech

Actividad práctica de API Fintech desarrollada con **Java 17**, **Spring Boot**, **MySQL**, **JPA**, **Swagger/OpenAPI**, consumo externo de **DolarAPI** y tests unitarios.

## Objetivo

Construir una API REST que gestione usuarios y cuentas. La API permite persistir datos en MySQL y consultar la cotización del dólar MEP para mostrar cuentas en dólares pesificadas usando la cotización de compra.

## Tecnologías

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- MySQL
- Swagger/OpenAPI
- JUnit 5
- Mockito
- DolarAPI

## Requisitos cubiertos

- Modelo de dominio con POO.
- Entidades `Usuario` y `Cuenta`.
- Herencia: `Persona -> Usuario` y `Cuenta -> CuentaPesos / CuentaDolares`.
- Interface: `Operable`.
- Persistencia en MySQL.
- Relación entre entidades: un usuario puede tener muchas cuentas.
- Endpoints REST mínimos y bonus.
- Consumo de API externa DolarAPI.
- Manejo de errores con excepciones custom.
- Swagger/OpenAPI.
- Tests unitarios.

## Crear base de datos

En MySQL ejecutar:

```sql
CREATE DATABASE fintech_db;
```

## Configuración

Por defecto el proyecto usa:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fintech_db
spring.datasource.username=root
spring.datasource.password=root
```

Si necesitás cambiar usuario o contraseña, editar:

```text
src/main/resources/application.properties
```

También se puede ejecutar con variables de entorno:

```bash
set DB_USER=root
set DB_PASSWORD=tu_password
set DB_URL=jdbc:mysql://localhost:3306/fintech_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Argentina/Buenos_Aires
```

## Ejecutar el proyecto

Desde la carpeta del proyecto:

```bash
mvn spring-boot:run
```

La API queda disponible en:

```text
http://localhost:8080
```

## Swagger

```text
http://localhost:8080/swagger-ui.html
```

## Endpoints principales

### Usuarios

```http
GET /usuarios
POST /usuarios
```

Ejemplo para crear usuario:

```json
{
  "nombre": "Agustin",
  "apellido": "Mediavilla",
  "email": "agustin@test.com"
}
```

### Cuentas

```http
GET /cuentas
POST /cuentas
GET /cuentas/{id}
PUT /cuentas/{id}
DELETE /cuentas/{id}
```

Ejemplo para crear cuenta en pesos:

```json
{
  "numero": "CTA-001",
  "saldo": 150000,
  "tipo": "PESOS",
  "usuarioId": 1
}
```

Ejemplo para crear cuenta en dólares:

```json
{
  "numero": "USD-001",
  "saldo": 1000,
  "tipo": "DOLARES",
  "usuarioId": 1
}
```

Cuando la cuenta es en dólares, la respuesta incluye:

```json
{
  "cotizacionMepCompra": 1185.50,
  "saldoPesificado": 1185500.00
}
```

### Dólar MEP

```http
GET /dolar/mep
```

Este endpoint consume DolarAPI:

```text
https://dolarapi.com/v1/dolares/bolsa
```

## Tests

Ejecutar:

```bash
mvn test
```

Incluye pruebas unitarias para:

- Conversión de dólares a pesos.
- Excepción custom de cuenta no encontrada.

## Colección Postman

La colección está en:

```text
postman/API-Fintech.postman_collection.json
```

Importarla en Postman y ejecutar los endpoints contra:

```text
http://localhost:8080
```
