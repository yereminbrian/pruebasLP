# Backend: qué hace cada capa y método

## Marca

Marca representa el fabricante. Repuesto tiene `@ManyToOne` hacia Marca, así que muchas piezas pueden ser de la misma marca.

MarcaController: `listar` devuelve marcas activas (GET); `buscar` devuelve una marca por ID; `crear` valida el request y responde 201; `actualizar` edita; `eliminar` delega baja lógica y responde 204.

MarcaService: `listarActivas` obtiene orden alfabético y convierte a DTO; `buscarPorId` llama al método privado `findActive`; `registrar` detecta nombres repetidos antes de persistir; `actualizar` excluye el ID actual al verificar nombre único; `darDeBaja` impide desactivar si hay repuestos activos asociados; `findActive` centraliza búsqueda y 404.

MarcaMapper: `toResponse` prepara JSON; `toEntity` crea una marca activa desde el request; `updateEntity` cambia solo los campos editables.

MarcaRepository: Spring Data genera consultas desde nombres. `findAllByActivoTrueOrderByNombreAsc` lista activas; `existsByNombreIgnoreCase` comprueba nombre duplicado; `existsByNombreIgnoreCaseAndIdNot` permite editar sin detectar como duplicado el registro mismo.

## Repuesto

RepuestoController: `listar` acepta filtro opcional `marcaId`; `stockBajo` llama la consulta especializada; `buscar` trae un ID; `crear` responde 201; `actualizar` reemplaza campos editables; `eliminar` solicita baja lógica y responde 204.

RepuestoService: `listar` elige consulta filtrada o general; `buscarPorId` recupera el activo; `registrar` verifica código único y marca activa; `actualizar` excluye el mismo ID en control de código y cambia la relación Marca; `darDeBaja` solo permite baja cuando stock llega a cero; `stockBajo` valida rango 1..100 y obtiene stock positivo menor al límite; `findActive` centraliza el 404 del repuesto; `findActiveBrand` valida la marca antes de relacionarla.

RepuestoMapper: `toResponse` devuelve campos simples e incluye `marcaId` y `marcaNombre`; `toEntity` crea el registro activo; `updateEntity` actualiza los campos y asociación; `copyFields` evita duplicar asignaciones.

RepuestoRepository: `findAllByActivoTrueOrderByNombreAsc` lista activos; `findAllByActivoTrueAndMarca_IdOrderByNombreAsc` filtra; `existsByCodigo` y `existsByCodigoAndIdNot` comprueban unicidad; `existsByActivoTrueAndMarca_Id` protege la baja de marca; `findStockBajo` aplica JPQL al inventario.

## Apoyo

Los DTO declaran contrato JSON y validaciones Jakarta. Las entidades representan tablas y Lombok genera getters/setters/constructor JPA. `GlobalExceptionHandler.manejarNegocio` convierte errores de negocio; `manejarValidacion` detalla fallos por campo; `manejarInterno` responde 500 sin exponer detalles internos. `CorsConfig.addCorsMappings` permite al Angular local llamar a la API. La migración V1 crea tablas, restricciones y ejemplos iniciales.
