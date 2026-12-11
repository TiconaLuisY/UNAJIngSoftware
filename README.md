# UNAJ Ing Software — Config Server, Eureka y Gateway

Cuatro microservicios de la guía, en carpetas independientes:

- `ms-config-server` — puerto 7070; entrega la configuración almacenada en `config-data` de este repositorio.
- `ms-eureka-server` — puerto 8761; registro y descubrimiento.
- `ms-catalogo-service` — puerto 8081; CRUD de categorías con PostgreSQL.
- `ms-gateway-server` — puerto 8080; ruta `/categoria/**` hacia Catálogo mediante Eureka.

## Antes de iniciar

Inicia PostgreSQL y crea la base `ms_catalogo`. La configuración espera usuario `postgres` y contraseña `123456`; modifícala en `config-data/ms-catalogo-service-development.yml` si es necesario.

## Orden de inicio

Ejecuta cada comando en una terminal distinta:

```zsh
cd ms-config-server && mvn spring-boot:run
cd ms-eureka-server && mvn spring-boot:run
cd ms-catalogo-service && mvn spring-boot:run
cd ms-gateway-server && mvn spring-boot:run
```

Luego verifica Eureka en <http://localhost:8761>, Swagger en <http://localhost:8081/doc/swagger-ui.html> y el Gateway en <http://localhost:8080/categoria>.
