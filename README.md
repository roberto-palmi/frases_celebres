# Proyecto API Frases Célebres

Este proyecto implementa una API REST con Spring Boot para gestionar frases célebres, autores y categorías.

## Requisitos

- Java 21
- Gradle
- PostgreSQL

## Puesta en marcha

1.  Clonar el repositorio.
2.  Configurar la base de datos en `src/main/resources/application.properties`:
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/frases_celebres
    spring.datasource.username=admin
    spring.datasource.password=admin
    ```
3.  Crear la base de datos `frases_celebres` en PostgreSQL.
4.  Ejecutar la aplicación:
    ```bash
    ./gradlew bootRun
    ```

## Usuarios

La aplicación cuenta con dos usuarios predefinidos:

| Usuario | Rol      | Permisos                              |
| :------ | :------- | :------------------------------------ |
| `admin` | ADMIN    | Acceso total (GET, POST, PUT, DELETE) |
| `user`  | STANDARD | Acceso de solo lectura (GET)          |

**Contraseña para ambos usuarios:** `admin`

## Documentación de la API

### Autores

- `GET /api/v1/autores` - Listar autores (paginado)
- `GET /api/v1/autores/{id}` - Detalle de autor
- `GET /api/v1/autores/{id}/frases` - Frases de un autor

### Categorías

- `GET /api/v1/categorias` - Listar categorías
- `GET /api/v1/categorias/{id}/frases` - Frases de una categoría

### Frases

- `GET /api/v1/frases` - Listar frases (paginado)
- `GET /api/v1/frases/{id}` - Detalle de frase (incrementa visitas)
- `GET /api/v1/frases/dia` - Frase del día
- `GET /api/v1/frases/search?texto=...` - Buscar frases por texto

(Los endpoints de escritura POST/PUT/DELETE requieren autenticación como ADMIN)

## Swagger / OpenAPI

La documentación de la API está disponible en:

- Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- OpenAPI JSON: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)
