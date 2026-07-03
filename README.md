# Library

Spring Boot alapú könyvtár alkalmazás szerzők és könyvek kezelésére.

## Felhasznált Technológiák

- Java 21
- Spring Boot 3.5
- Spring Data JPA
- Spring Security
- Liquibase
- H2
- OpenAPI / Swagger UI

## Futtatás

Dev profillal:

```powershell
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Alap URL:

```text
http://localhost:8080
```

## Elérések

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- H2 console: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:library`
  - H2 user: `root`
  - H2 password: `admin`

## Felhasználók

```text
admin / admin - ADMIN role
user / user   - USER role
```

## Author API

Az author végpontok alap útvonala:

```text
/api/authors
```

A projekt tartalmaz CRUD végpontokat és egy POST alapú query végpontot:

```text
POST /api/authors/query
```

A query Criteria API-val működik, és szűrhető név, születési dátum, származási ország és könyv darabszám alapján.

## Build

```powershell
mvn clean install
```

## Tesztek futtatása

Integrációs tesztek futtatása:

```powershell
mvn verify -Pintegration-test
```

## Postman

A Postman collection itt található:

```text
postman/library-author.postman_collection.json
```
