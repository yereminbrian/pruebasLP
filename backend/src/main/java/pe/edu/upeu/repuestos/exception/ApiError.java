package pe.edu.upeu.repuestos.exception;

import java.time.Instant;
import java.util.Map;

/** Estructura consistente de error enviada por todos los endpoints. */
public record ApiError(Instant timestamp, int status, String mensaje, String ruta, Map<String, String> campos) {}
