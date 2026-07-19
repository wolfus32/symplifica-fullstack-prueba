[README.md](https://github.com/user-attachments/files/30169968/README.md)
# Symplifica - Dashboard de Empleados

Dashboard unificado (Spring Boot + Vue 3) para gestionar empleados y beneficios, con integración a OpenStreetMap (Nominatim).

## Estructura del repositorio

```
PROYECTO_SYMPLIFICA/
├── backend/springboot-mvc   -> API REST (Spring Boot)
└── install_n_create         -> Dashboard (Vue 3)
```

## Backend

Requisitos: Java 21, PostgreSQL

```bash
git clone <url-del-repositorio>
cd PROYECTO_SYMPLIFICA/backend/springboot-mvc
psql -U postgres -c "CREATE DATABASE symplifica_db;"
./mvnw spring-boot:run
```

Las tablas se crean automáticamente al arrancar. El proyecto espera Postgres en el puerto `5433`; ajusta `spring.datasource.url`, `username` y `password` en `src/main/resources/application.properties` según tu instalación local.

La API queda en `http://localhost:8080`

### Endpoints principales

```
GET    /api/employees
POST   /api/employees
GET    /api/employees/{id}
PUT    /api/employees/{id}
DELETE /api/employees/{id}
GET    /api/employees/{id}/location

GET    /api/employees/{employeeId}/benefits
POST   /api/employees/{employeeId}/benefits
PUT    /api/benefits/{id}
DELETE /api/benefits/{id}
```

### Pruebas unitarias

```bash
./mvnw test
```

## Frontend

Requisitos: Node.js 22+, backend corriendo en `http://localhost:8080`

```bash
cd PROYECTO_SYMPLIFICA/install_n_create
npm install
npm run dev
```

Abrir `http://localhost:5173`

La URL del backend se configura en el archivo `.env`:

```
VITE_API_URL=http://localhost:8080/api
```
