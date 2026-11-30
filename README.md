# Guía de referencia: Marcas y Repuestos

Proyecto didáctico para practicar un CRUD con Spring Boot, Java 21, Oracle/Flyway y Angular. Entidades principales: Marca y Repuesto. La relación es Marca 1:N Repuesto.

## Incluye

- CRUD REST completo de marcas y repuestos.
- Baja lógica, validaciones, códigos únicos y manejo uniforme de errores.
- Filtro de repuestos por marca y endpoint de stock bajo.
- Formularios y listados Angular para CRUD de marcas y repuestos.
- Migración Flyway Oracle con datos iniciales.
- Comentarios en los métodos y guías por capa que explican cada método.

## Ejecutar backend

Configura las variables de entorno de Oracle en PowerShell, usando tu usuario y clave:

    $env:ORACLE_URL = 'jdbc:oracle:thin:@//localhost:1522/FREEPDB1'
    $env:ORACLE_USERNAME = 'TU_USUARIO'
    $env:ORACLE_PASSWORD = 'TU_CLAVE'
    .\mvnw.cmd spring-boot:run

Flyway ejecutará `V1__crear_marcas_y_repuestos.sql`. Usa un esquema Oracle limpio destinado a esta guía. Hibernate valida el esquema; no lo crea automáticamente.

## Ejecutar frontend

En otra terminal:

    npm ci
    npm start

Abre http://localhost:4200. La URL de API se cambia en `frontend/src/environments/environment.ts`.

## Endpoints

Marcas: GET `/api/v1/marcas`, GET `/api/v1/marcas/{id}`, POST `/api/v1/marcas`, PUT `/api/v1/marcas/{id}`, DELETE `/api/v1/marcas/{id}`.

Repuestos: GET `/api/v1/repuestos?marcaId=1`, GET `/api/v1/repuestos/{id}`, POST `/api/v1/repuestos`, PUT `/api/v1/repuestos/{id}`, DELETE `/api/v1/repuestos/{id}`, GET `/api/v1/repuestos/stock-bajo?limite=10`.

Ejemplo JSON para crear repuesto:

    {
      "codigo": "BOS-ESC-002",
      "nombre": "Escobillas para taladro",
      "descripcion": "Repuesto compatible de carbón",
      "precio": 19.50,
      "stock": 8,
      "marcaId": 1
    }

## Orden de estudio

Lee primero `backend/GUIA_METODOS.md` para seguir Controller -> Service -> Mapper/Repository. Luego lee `frontend/GUIA_METODOS.md` para seguir la ruta hasta el servicio HTTP. Prueba primero marcas con un cliente REST; después usa la UI de repuestos.
