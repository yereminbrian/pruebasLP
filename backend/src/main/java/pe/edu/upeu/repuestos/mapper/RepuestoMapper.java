package pe.edu.upeu.repuestos.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.repuestos.dto.RepuestoRequest;
import pe.edu.upeu.repuestos.dto.RepuestoResponse;
import pe.edu.upeu.repuestos.entity.Marca;
import pe.edu.upeu.repuestos.entity.Repuesto;

/** Traduce entre entidades de repuesto y contratos JSON. */
@Component
public class RepuestoMapper {
    /** Responde con campos simples y datos de marca sin exponer proxies JPA. */
    public RepuestoResponse toResponse(Repuesto r) {
        return new RepuestoResponse(r.getId(), r.getMarca().getId(), r.getMarca().getNombre(), r.getCodigo(), r.getNombre(), r.getSistema(),
                r.getPrecio(), r.getStock(), r.isActivo());
    }
    /** Crea una entidad activa y conecta la marca ya validada. */
    public Repuesto toEntity(RepuestoRequest request, Marca marca) {
        Repuesto r = new Repuesto();
        copyFields(request, r);
        r.setMarca(marca);
        r.setActivo(true);
        return r;
    }
    /** Modifica los datos permitidos y actualiza la relación con marca. */
    public void updateEntity(RepuestoRequest request, Repuesto r, Marca marca) {
        copyFields(request, r);
        r.setMarca(marca);
    }
    /** Reutiliza asignaciones comunes entre alta y edición. */
    private void copyFields(RepuestoRequest request, Repuesto r) {
        r.setCodigo(request.codigo().trim().toUpperCase());
        r.setNombre(request.nombre().trim());
        r.setSistema(request.sistema());
        r.setPrecio(request.precio());
        r.setStock(request.stock());
    }
}
