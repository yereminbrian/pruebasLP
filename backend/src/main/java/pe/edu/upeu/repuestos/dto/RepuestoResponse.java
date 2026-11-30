package pe.edu.upeu.repuestos.dto;

import java.math.BigDecimal;

/** JSON público de un repuesto, con ID y nombre de la marca asociada. */
public record RepuestoResponse(Long id, String codigo, String nombre, String descripcion,
                               BigDecimal precio, Integer stock, boolean activo,
                               Long marcaId, String marcaNombre) {}
