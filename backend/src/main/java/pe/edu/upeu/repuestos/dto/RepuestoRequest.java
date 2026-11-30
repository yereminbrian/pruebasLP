package pe.edu.upeu.repuestos.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/** JSON recibido para registrar o actualizar un repuesto. */
public record RepuestoRequest(
        @NotBlank(message = "El código es obligatorio")
        @Size(max = 20, message = "El código no debe superar 20 caracteres") String codigo,
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 3, max = 120, message = "El nombre debe tener de 3 a 120 caracteres") String nombre,
        @Size(max = 250, message = "La descripción no debe superar 250 caracteres") String descripcion,
        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que cero") BigDecimal precio,
        @NotNull(message = "El stock es obligatorio")
        @PositiveOrZero(message = "El stock no puede ser negativo") Integer stock,
        @NotNull(message = "La marca es obligatoria") @Positive(message = "Selecciona una marca válida") Long marcaId
) {}
