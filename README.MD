# API REST – Sistema de Biblioteca

API REST para la gestión de usuarios, libros, ejemplares y préstamos de una biblioteca. Desarrollada con Java 17 y Spring Boot, con base de datos PostgreSQL, todo desplegable mediante Docker.

## Tecnologías

- Java 17
- Spring Boot 3.5.16
- Spring Data JPA
- Maven
- PostgreSQL 16
- Docker y Docker Compose

## Modelo de datos

El sistema maneja cuatro entidades:

- **Usuario**: persona registrada en la biblioteca.
- **Libro**: ficha de catálogo (título, ISBN, autor, etc.).
- **Ejemplar**: copia física de un libro. Un libro puede tener varios ejemplares.
- **Préstamo**: registro del préstamo de un ejemplar a un usuario.

> **Nota de diseño:** el enunciado menciona que un libro puede tener varios ejemplares. Por eso se añadió la entidad **Ejemplar**, que representa cada copia física. Los préstamos se asocian a un ejemplar concreto (la copia que se lleva el usuario), y a través de él se conoce el libro. Esto permite controlar la disponibilidad por ejemplar y cumplir el requisito de “ejemplares disponibles por ISBN”.

### Reglas de negocio implementadas

- Un usuario no puede tener más de un préstamo activo a la vez.
- Solo se pueden prestar ejemplares que estén disponibles.
- El estado del préstamo (ACTIVO / VENCIDO / DEVUELTO) se calcula comparando la fecha actual con la fecha de devolución.

## Requisitos previos

- Docker y Docker Compose instalados.

## Cómo ejecutar el proyecto

1. Clonar el repositorio:
   ```bash
   https://github.com/Alejo-sz-dev/Biblioteca.git
   cd biblioteca-backend
   ```

2. Crear el archivo de variables de entorno a partir del ejemplo:
   ```bash
   cp .env.example .env
   ```
   (Puedes ajustar los puertos en `.env` si alguno está ocupado en tu máquina.)

3. Levantar la aplicación (API + base de datos):
   ```bash
   docker compose up -d
   ```

4. La API estará disponible en `http://localhost:8080`.

## Variables de entorno

| Variable      | Descripción                        | Valor por defecto |
|---------------|------------------------------------|-------------------|
| DB_USER       | Usuario de la base de datos        | admin             |
| DB_PASSWORD   | Contraseña de la base de datos     | admin123          |
| DB_NAME       | Nombre de la base de datos         | biblioteca        |
| DB_PORT       | Puerto de PostgreSQL en el host    | 5435              |
| API_PORT      | Puerto de la API en el host        | 8080              |

## Cargar datos de prueba

El repositorio incluye un respaldo con datos de prueba en `dump/biblioteca.dump`. Con la aplicación levantada, restáuralo con:

```bash
./dump/restaurar.sh
```

## Endpoints principales

### Usuarios

- `GET /api/usuarios` — listar todos
- `GET /api/usuarios/{id}` — consultar por ID
- `POST /api/usuarios` — crear
- `PUT /api/usuarios/{id}` — actualizar
- `DELETE /api/usuarios/{id}` — eliminar

### Libros

- `GET /api/libros` — listar todos
- `GET /api/libros/{id}` — consultar por ID
- `POST /api/libros` — crear
- `PUT /api/libros/{id}` — actualizar
- `DELETE /api/libros/{id}` — eliminar

### Ejemplares

- `GET /api/ejemplares` — listar todos
- `POST /api/ejemplares/libro/{libroId}` — crear un ejemplar para un libro
- `DELETE /api/ejemplares/{id}` — eliminar
- `GET /api/ejemplares/disponibles?isbn={isbn}` — ejemplares disponibles de un libro por su ISBN

### Préstamos

- `GET /api/prestamos` — listar todos
- `POST /api/prestamos?usuarioId={id}&ejemplarId={id}` — registrar un préstamo
- `GET /api/prestamos/usuario/{usuarioId}` — préstamos de un usuario
- `GET /api/prestamos/libro/{libroId}` — préstamos de un libro