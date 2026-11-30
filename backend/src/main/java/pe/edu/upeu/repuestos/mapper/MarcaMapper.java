package pe.edu.upeu.repuestos.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.repuestos.dto.MarcaRequest;
import pe.edu.upeu.repuestos.dto.MarcaResponse;
import pe.edu.upeu.repuestos.entity.Marca;

/** Convierte marcas entre entidades JPA y DTO de la API. */
@Component
public class MarcaMapper {
    /** Proyecta los datos de una entidad al JSON de respuesta. */
    public MarcaResponse toResponse(Marca marca) {
        return new MarcaResponse(marca.getId(), marca.getNombre(), marca.getPaisOrigen(), marca.isActivo());
    }
    /** Construye una marca nueva activa a partir del request validado. */
    public Marca toEntity(MarcaRequest request) {
        return new Marca(request.nombre().trim(), request.paisOrigen(), true);
    }
    /** Copia los campos editables manteniendo el ID y el estado. */
    public void updateEntity(MarcaRequest request, Marca marca) {
        marca.setNombre(request.nombre().trim());
        marca.setPaisOrigen(request.paisOrigen());
    }
}
