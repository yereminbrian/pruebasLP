package pe.edu.upeu.repuestos.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.repuestos.dto.MarcaRequest;
import pe.edu.upeu.repuestos.dto.MarcaResponse;
import pe.edu.upeu.repuestos.service.MarcaService;
import java.util.List;

/** Endpoints HTTP del recurso marcas. */
@RestController
@RequestMapping("/api/v1/marcas")
@RequiredArgsConstructor
public class MarcaController {
    private final MarcaService service;
    /** GET lista marcas activas. */
    @GetMapping public ResponseEntity<List<MarcaResponse>> listar() { return ResponseEntity.ok(service.listarActivas()); }
    /** GET por ID responde la marca activa o 404. */
    @GetMapping("/{id}") public ResponseEntity<MarcaResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
    /** POST valida y crea, devolviendo 201 Created. */
    @PostMapping public ResponseEntity<MarcaResponse> crear(@Valid @RequestBody MarcaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(request));
    }
    /** PUT valida y actualiza los datos de la marca. */
    @PutMapping("/{id}") public ResponseEntity<MarcaResponse> actualizar(
            @PathVariable Long id, @Valid @RequestBody MarcaRequest request) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }
    /** DELETE realiza baja lógica y responde 204 sin cuerpo. */
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.darDeBaja(id); return ResponseEntity.noContent().build();
    }
}
