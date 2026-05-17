# Microservicio

## Nombre:
ms-pedidos

### Autor: Angali Roman

## Descripción del microservicio
Microservicio REST desarrollado con Spring Boot para la gestión de pedidos. Permite registrar, listar, buscar, actualizar estado y eliminar pedidos mediante endpoints REST.

## Tecnologías utilizadas
- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL (Neon)
- Maven
- Docker
- Render
- Lombok
- Jakarta Validation

## Endpoints disponibles

| Método | Endpoint            | Descripción                     |
|--------|---------------------|---------------------------------|
| POST   | /api/pedidos        | Crear pedido                    |
| GET    | /api/pedidos      | Listar pedidos                  |
| GET    | /api/pedidos/{id} | Obtener pedido por ID           |
| PATCH  | /api/pedidos/{id} | Actualizar solo estado de pedido |
| DELETE | /api/pedidos/{id} | Eliminar pedido                |

## Variables de entorno necesarias

```env
SPRING_DATASOURCE_URL=
SPRING_DATASOURCE_USERNAME=
SPRING_DATASOURCE_PASSWORD=
SPRING_JPA_HIBERNATE_DDL_AUTO=update
SERVER_PORT=8081
```

## Instrucciones para ejecutar en local
1. Clonar el repositorio:
```
git clone https://github.com/Angalii/ms-pedidos.git
```
2. Configurar las variables de entorno o el archivo application.properties.
3. Ejecutar el proyecto.
4. Probar endpoints con Postman.

## Instrucciones básicas de despliegue
1. Crear un Web Service en Render.
2. Conectar el repositorio de GitHub.
3. Configurar las variables de entorno.
4. Construir mediante Dockerfile.
5. Desplegar el servicio.

## URL del servicio desplegado
https://ms-pedidos-sumn.onrender.com/