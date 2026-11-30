package pe.edu.upeu.repuestos.dto;

/** JSON público de una marca. */
public record MarcaResponse(Long id, String nombre, String paisOrigen, boolean activo) {}
