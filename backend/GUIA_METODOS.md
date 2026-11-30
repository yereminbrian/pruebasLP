# Guía de métodos del backend

## Marca (consulta únicamente)

- `MarcaController.listar`: GET de marcas activas.
- `MarcaService.listarActivas`: consulta ordenada y convierte cada entidad a respuesta.
- `MarcaRepository.findAllByActivoTrueOrderByNombreAsc`: consulta generada por Spring Data.
- `MarcaMapper.toResponse`: evita exponer directamente la entidad JPA.

No existen POST, PUT ni DELETE para marcas.

## Repuesto (CRUD)

- `RepuestoController.listar`, `buscar`, `crear`, `actualizar`, `eliminar`: endpoints HTTP para catálogo, detalle, alta, edición y baja lógica.
- `RepuestoController.stockBajo`: consulta de existencias con mínimo entre 1 y 100.
- `RepuestoService.registrar` y `actualizar`: comprueban que el código sea único y que la marca exista y esté activa.
- `RepuestoService.darDeBaja`: desactiva solo si el stock es cero; si es mayor, devuelve 409.
- `RepuestoService.stockBajo`: valida el límite y delega la búsqueda.
- `RepuestoService.findActive` y `findActiveBrand`: centralizan las búsquedas y errores 404/409.
- `RepuestoService.normalizarCodigo`: recorta espacios y convierte el código a mayúsculas antes de validar unicidad.
- `RepuestoMapper`: convierte entre JSON y entidades sin enviar relaciones JPA como objetos anidados.
- `RepuestoRepository`: contiene consultas derivadas y JPQL para lista, filtro por marca, duplicidad y stock bajo.

## Validación y errores

`RepuestoRequest` aplica validaciones Bean Validation: código requerido hasta 15 caracteres y nombre requerido hasta 100; sistema en la lista permitida; precio mayor que cero; stock no negativo; marca obligatoria. `GlobalExceptionHandler` uniformiza errores de validación y negocio. `CorsConfig` permite que Angular local acceda al API.

## Base de datos

La migración Flyway V1 está deliberadamente vacía para que el estudiante escriba el DDL indicado en `src/main/resources/db/migration/V1__catalogo.sql`. `MARCAS` y `REPUESTOS`, restricciones de unicidad y checks de precio/stock/activo, y una FK desde `REPUESTOS.MARCA_ID`. Después Hibernate valida el esquema con `ddl-auto: validate`.

