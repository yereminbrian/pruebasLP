package pe.edu.upeu.repuestos.dto;

import java.math.BigDecimal;

/** JSON público de un repuesto, con ID y nombre de la marca asociada. */
public record RepuestoResponse(Long id, Long marcaId, String marcaNombre, String codigo, String nombre, String sistema,
                               BigDecimal precio, Integer stock, boolean activo) {}
