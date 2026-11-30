package pe.edu.upeu.repuestos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** JSON de entrada para crear o modificar una marca. */
public record MarcaRequest(
        @NotBlank(message = "El nombre de la marca es obligatorio")
        @Size(max = 80, message = "El nombre no debe superar 80 caracteres") String nombre,
        @Size(max = 60, message = "El país no debe superar 60 caracteres") String paisOrigen
) {}
