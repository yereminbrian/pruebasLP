# Sistema de marcas y repuestos

Proyecto de práctica con Spring Boot, Java 21, Oracle/Flyway y Angular. **Marca es de solo lectura**; **Repuesto tiene CRUD completo**.

## Reglas

- Marca: `id`, 
ombre` único y `activo`. La API solo expone consultas GET.
- Repuesto: `id`, `marca_id`, `codigo` único de hasta 15 caracteres, 
ombre` de hasta 100 caracteres, `sistema`, `precio`, `stock`, `activo`.
- `sistema`: `MOTOR`, `FRENOS`, `ELECTRICO` o `SUSPENSION`.
- Precio `> 0`; stock entero `>= 0`; el mínimo de consulta va de 1 a 100.
- Para registrar o editar se exige una marca activa. Solo se da de baja un repuesto con stock 0 (DELETE lógico).
- `V1__crear_marcas_y_repuestos.sql` queda vacío intencionalmente. Llénalo con el DDL y datos de marcas activas antes de iniciar: con Hibernate en `validate`, la aplicación necesita que las tablas ya existan.

## Ejecutar

Configura credenciales Oracle en PowerShell y ejecuta el backend:

```powershell
$env:ORACLE_URL = 'jdbc:oracle:thin:@//localhost:1522/FREEPDB1'
$env:ORACLE_USERNAME = 'TU_USUARIO'
$env:ORACLE_PASSWORD = 'TU_CLAVE'
cd backend
.\mvnw.cmd spring-boot:run
```

En otra terminal inicia Angular:

```powershell
cd frontend
npm ci
npm start
```

Interfaz: http://localhost:4200. API predeterminada: `http://localhost:8080/api/v1`.

## Endpoints

- `GET /marcas` — marcas activas ordenadas por nombre (solo lectura).
- `GET /repuestos?marcaId=1` — lista activos, filtro de marca opcional.
- `GET /repuestos/{id}` — detalle activo.
- `POST /repuestos` — registrar.
- `PUT /repuestos/{id}` — editar.
- `DELETE /repuestos/{id}` — baja lógica, solo con stock cero.
- `GET /repuestos/stock-bajo?minimo=10` — activos con stock menor o igual al mínimo (1–100).

Ejemplo de request POST/PUT:

```json
{
  "marcaId": 1,
  "codigo": "BOS-MOT-001",
  "nombre": "Pastillas de freno",
  "sistema": "MOTOR",
  "precio": 19.50,
  "stock": 8
}
```

Lee `backend/GUIA_METODOS.md` y `frontend/GUIA_METODOS.md` para comprender cada capa.


