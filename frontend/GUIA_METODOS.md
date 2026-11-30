# Guía de métodos del frontend

## Marcas

La ruta `/marcas` carga `MarcaLista`. `ngOnInit` invoca `cargar`, que consulta el endpoint GET y presenta los estados de carga/error. No hay controles ni métodos para crear, editar o eliminar marcas.

## Repuestos

- `RepuestoService` concentra GET, POST, PUT y DELETE del API.
- `RepuestoLista.ngOnInit` carga marcas activas y repuestos.
- `cambiarMarca` aplica el filtro opcional de marca.
- `filtrarStockBajo` valida el mínimo 1–100 y consulta el endpoint de stock bajo.
- `mostrarTodos` restablece la lista general.
- `eliminar` confirma la baja lógica; la API rechaza la operación si hay stock.
- `RepuestoFormulario.ngOnInit` carga marcas activas y detecta si se registra o edita.
- `cargarRepuesto` precarga datos para editar.
- `guardar` valida los controles y elige POST o PUT.
- `manejarError` muestra mensajes de validación, duplicidad y otras reglas de negocio.

Los modelos TypeScript representan los JSON. Las validaciones del navegador ayudan al usuario, mientras que el backend vuelve a validar todas las reglas.
