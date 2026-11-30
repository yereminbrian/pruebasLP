package pe.edu.upeu.repuestos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.upeu.repuestos.dto.MarcaRequest;
import pe.edu.upeu.repuestos.dto.MarcaResponse;
import pe.edu.upeu.repuestos.entity.Marca;
import pe.edu.upeu.repuestos.mapper.MarcaMapper;
import pe.edu.upeu.repuestos.repository.MarcaRepository;
import pe.edu.upeu.repuestos.repository.RepuestoRepository;
import java.util.List;

/** Reglas de negocio del CRUD de marcas. */
@Service
@RequiredArgsConstructor
public class MarcaService {
    private final MarcaRepository repository;
    private final RepuestoRepository repuestoRepository;
    private final MarcaMapper mapper;

    /** Devuelve solo marcas activas ordenadas para alimentar el frontend. */
    @Transactional(readOnly = true)
    public List<MarcaResponse> listarActivas() {
        return repository.findAllByActivoTrueOrderByNombreAsc().stream().map(mapper::toResponse).toList();
    }
    /** Busca una marca activa por ID o responde 404. */
    @Transactional(readOnly = true)
    public MarcaResponse buscarPorId(Long id) { return mapper.toResponse(findActive(id)); }
    /** Evita nombres duplicados y guarda una marca nueva. */
    @Transactional
    public MarcaResponse registrar(MarcaRequest request) {
        if (repository.existsByNombreIgnoreCase(request.nombre().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe una marca con ese nombre");
        }
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }
    /** Actualiza una marca y comprueba que el nombre no pertenezca a otro ID. */
    @Transactional
    public MarcaResponse actualizar(Long id, MarcaRequest request) {
        Marca marca = findActive(id);
        if (repository.existsByNombreIgnoreCaseAndIdNot(request.nombre().trim(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El nombre ya pertenece a otra marca");
        }
        mapper.updateEntity(request, marca);
        return mapper.toResponse(repository.save(marca));
    }
    /** Aplica baja lógica solo si no quedan repuestos activos de la marca. */
    @Transactional
    public void darDeBaja(Long id) {
        Marca marca = findActive(id);
        if (repuestoRepository.existsByActivoTrueAndMarca_Id(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La marca tiene repuestos activos asociados");
        }
        marca.setActivo(false);
        repository.save(marca);
    }
    /** Comparte la búsqueda de marca activa y la respuesta 404 entre operaciones. */
    private Marca findActive(Long id) {
        return repository.findById(id).filter(Marca::isActivo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Marca no encontrada: " + id));
    }
}
