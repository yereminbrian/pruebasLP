package pe.edu.upeu.repuestos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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
}
