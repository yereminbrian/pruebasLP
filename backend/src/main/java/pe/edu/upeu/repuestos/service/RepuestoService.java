package pe.edu.upeu.repuestos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.upeu.repuestos.dto.RepuestoRequest;
import pe.edu.upeu.repuestos.dto.RepuestoResponse;
import pe.edu.upeu.repuestos.entity.Marca;
import pe.edu.upeu.repuestos.entity.Repuesto;
import pe.edu.upeu.repuestos.mapper.RepuestoMapper;
import pe.edu.upeu.repuestos.repository.MarcaRepository;
import pe.edu.upeu.repuestos.repository.RepuestoRepository;
import java.util.List;

/** Reglas de negocio del inventario de repuestos. */
@Service
@RequiredArgsConstructor
public class RepuestoService {
    private final RepuestoRepository repository;
    private final MarcaRepository marcaRepository;
    private final RepuestoMapper mapper;

    /** Lista repuestos activos y aplica el filtro de marca si fue enviado. */
    @Transactional(readOnly = true)
    public List<RepuestoResponse> listar(Long marcaId) {
        List<Repuesto> encontrados = marcaId == null
                ? repository.findAllByActivoTrueOrderByNombreAsc()
                : repository.findAllByActivoTrueAndMarca_IdOrderByNombreAsc(marcaId);
        return encontrados.stream().map(mapper::toResponse).toList();
    }
    /** Busca un repuesto por ID o responde 404. */
    @Transactional(readOnly = true)
    public RepuestoResponse buscarPorId(Long id) { return mapper.toResponse(findActive(id)); }
    /** Valida unicidad y marca, guarda el repuesto y devuelve su respuesta. */
    @Transactional
    public RepuestoResponse registrar(RepuestoRequest request) {
        if (repository.existsByCodigo(request.codigo().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe el código " + request.codigo());
        }
        Marca marca = findActiveBrand(request.marcaId());
        return mapper.toResponse(repository.save(mapper.toEntity(request, marca)));
    }
    /** Actualiza un repuesto existente sin permitir código duplicado. */
    @Transactional
    public RepuestoResponse actualizar(Long id, RepuestoRequest request) {
        Repuesto repuesto = findActive(id);
        if (repository.existsByCodigoAndIdNot(request.codigo().trim(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El código ya pertenece a otro repuesto");
        }
        mapper.updateEntity(request, repuesto, findActiveBrand(request.marcaId()));
        return mapper.toResponse(repository.save(repuesto));
    }
    /** Da de baja lógicamente el repuesto solo si su stock está en cero. */
    @Transactional
    public void darDeBaja(Long id) {
        Repuesto r = findActive(id);
        if (r.getStock() > 0) throw new ResponseStatusException(HttpStatus.CONFLICT,
                "No se puede desactivar un repuesto con stock disponible");
        r.setActivo(false);
        repository.save(r);
    }
    /** Lista repuestos activos con existencias positivas debajo del límite. */
    @Transactional(readOnly = true)
    public List<RepuestoResponse> stockBajo(Integer limite) {
        if (limite == null || limite < 1 || limite > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El límite debe estar entre 1 y 100");
        }
        return repository.findStockBajo(limite).stream().map(mapper::toResponse).toList();
    }
    /** Recupera repuesto activo o produce 404. */
    private Repuesto findActive(Long id) {
        return repository.findById(id).filter(Repuesto::isActivo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Repuesto no encontrado: " + id));
    }
    /** Recupera una marca válida para asociarla al repuesto. */
    private Marca findActiveBrand(Long id) {
        return marcaRepository.findById(id).filter(Marca::isActivo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Marca no encontrada: " + id));
    }
}
