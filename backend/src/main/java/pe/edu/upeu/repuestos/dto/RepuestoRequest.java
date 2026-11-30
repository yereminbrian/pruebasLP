package pe.edu.upeu.repuestos.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/** JSON recibido para registrar o actualizar un repuesto. */
public record RepuestoRequest(
        @NotBlank(message = "El código es obligatorio")
        @Size(max = 15, message = "El código no debe superar 15 caracteres") String codigo,
        @NotBlank(message = "El nombre es obligatorio") @Size(max = 100, message = "El nombre no debe superar 100 caracteres") String nombre,
        @NotBlank(message = "El sistema es obligatorio")
        @Pattern(regexp = "^(MOTOR|FRENOS|ELECTRICO|SUSPENSION)$", message = "El sistema debe ser MOTOR, FRENOS, ELECTRICO o SUSPENSION") String sistema,
        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que cero") BigDecimal precio,
        @NotNull(message = "El stock es obligatorio")
        @PositiveOrZero(message = "El stock no puede ser negativo") Integer stock,
        @NotNull(message = "La marca es obligatoria") @Positive(message = "Selecciona una marca válida") Long marcaId
) {}
