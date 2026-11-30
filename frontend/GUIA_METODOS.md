# Frontend: recorrido y métodos

## Recorrido

`app.routes.ts` monta MainLayout y carga las rutas de repuestos bajo demanda. `repuestos.routes.ts` relaciona listado, alta y edición. `app.config.ts` registra Router y HttpClient. `environment.ts` contiene la URL del backend.

## Servicios

MarcaService: `listarActivas` carga opciones; `obtenerPorId` obtiene detalle; `registrar` crea; `actualizar` edita; `eliminar` solicita baja lógica.

RepuestoService: `listar` carga todos o filtra por marca; `obtenerPorId` precarga edición; `registrar` envía POST; `actualizar` envía PUT; `stockBajo` consulta el umbral; `eliminar` solicita baja.

## Página y formulario

MarcaLista: `ngOnInit` carga la lista; `cargar` administra estados HTTP; `eliminar` confirma baja y presenta conflicto si aún hay repuestos.

MarcaFormulario: `ngOnInit` identifica alta/edición y precarga los datos; `guardar` valida y selecciona POST o PUT; `manejarError` muestra errores de validación o negocio.

RepuestoLista: el constructor recibe los servicios; `ngOnInit` trae marcas y repuestos; `cambiarMarca` interpreta el selector y vuelve a consultar; `cargarRepuestos` gestiona la carga y respuesta HTTP; `eliminar` confirma acción y solicita baja, luego refresca. `ChangeDetectorRef` notifica a Angular del resultado asíncrono.

RepuestoFormulario: `ngOnInit` carga marcas y detecta modo edición por parámetro de ruta; `cargarRepuesto` obtiene el detalle y precarga los controles; `guardar` valida y elige POST o PUT; `manejarError` muestra errores por campo o conflicto conservando los valores.

Reactive Forms define validaciones locales. `ChangeDetectorRef.markForCheck()` avisa a Angular zoneless que debe actualizar la vista al llegar una respuesta HTTP. El HTML presenta los errores y estados; CSS da estilos a cada página.
