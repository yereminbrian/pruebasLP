package pe.edu.upeu.repuestos.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.repuestos.dto.RepuestoRequest;
import pe.edu.upeu.repuestos.dto.RepuestoResponse;
import pe.edu.upeu.repuestos.service.RepuestoService;
import java.util.List;

/** Endpoints HTTP del recurso repuestos. */
@RestController
@RequestMapping("/api/v1/repuestos")
@RequiredArgsConstructor
public class RepuestoController {
    private final RepuestoService service;
    /** GET lista activos y acepta marcaId como filtro opcional. */
    @GetMapping public ResponseEntity<List<RepuestoResponse>> listar(@RequestParam(required = false) Long marcaId) {
        return ResponseEntity.ok(service.listar(marcaId));
    }
    /** GET lista repuestos que están en el mínimo indicado; mínimo permitido: 1 a 100. */
    @GetMapping("/stock-bajo") public ResponseEntity<List<RepuestoResponse>> stockBajo(
            @RequestParam(defaultValue = "10") Integer minimo) {
        return ResponseEntity.ok(service.stockBajo(minimo));
    }
    /** GET por ID responde el repuesto activo o 404. */
    @GetMapping("/{id}") public ResponseEntity<RepuestoResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
    /** POST valida y registra el repuesto, devolviendo 201 Created. */
    @PostMapping public ResponseEntity<RepuestoResponse> crear(@Valid @RequestBody RepuestoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(request));
    }
    /** PUT valida y actualiza el repuesto. */
    @PutMapping("/{id}") public ResponseEntity<RepuestoResponse> actualizar(
            @PathVariable Long id, @Valid @RequestBody RepuestoRequest request) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }
    /** DELETE da de baja lógicamente solo cuando el stock es cero; si no, responde 409. */
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.darDeBaja(id); return ResponseEntity.noContent().build();
    }
}
