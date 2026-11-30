package pe.edu.upeu.repuestos.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.repuestos.dto.MarcaResponse;
import pe.edu.upeu.repuestos.entity.Marca;

/** Convierte marcas entre entidades JPA y DTO de la API. */
@Component
public class MarcaMapper {
    /** Proyecta los datos de una entidad al JSON de respuesta. */
    public MarcaResponse toResponse(Marca marca) {
        return new MarcaResponse(marca.getId(), marca.getNombre(), marca.isActivo());
    }
}
