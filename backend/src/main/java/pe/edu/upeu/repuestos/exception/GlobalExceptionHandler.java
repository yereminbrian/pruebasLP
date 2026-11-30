package pe.edu.upeu.repuestos.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/** Centraliza excepciones para que la API devuelva errores JSON uniformes. */
@RestControllerAdvice
public class GlobalExceptionHandler {
    /** Maneja errores de negocio y conserva su código HTTP, como 404 o 409. */
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiError> manejarNegocio(ResponseStatusException ex, HttpServletRequest request) {
        int status = ex.getStatusCode().value();
        ApiError body = new ApiError(Instant.now(), status, ex.getReason(), request.getRequestURI(), null);
        return ResponseEntity.status(status).body(body);
    }
    /** Recoge errores de Jakarta Validation y detalla cada campo inválido. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> manejarValidacion(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> campos = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(e -> campos.putIfAbsent(e.getField(), e.getDefaultMessage()));
        ApiError body = new ApiError(Instant.now(), 400, "Hay campos inválidos", request.getRequestURI(), campos);
        return ResponseEntity.badRequest().body(body);
    }
    /** Evita filtrar detalles internos ante una excepción inesperada. */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> manejarInterno(Exception ex, HttpServletRequest request) {
        ApiError body = new ApiError(Instant.now(), 500, "Error interno del servidor", request.getRequestURI(), null);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
