package pe.edu.upeu.repuestos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.repuestos.dto.MarcaResponse;
import pe.edu.upeu.repuestos.entity.Marca;
import pe.edu.upeu.repuestos.mapper.MarcaMapper;
import pe.edu.upeu.repuestos.repository.MarcaRepository;
import java.util.List;

/** Consulta de marcas activas; este recurso no ofrece operaciones de escritura. */
@Service
@RequiredArgsConstructor
public class MarcaService {
    private final MarcaRepository repository;
    private final MarcaMapper mapper;

    /** Devuelve solo marcas activas ordenadas para alimentar el frontend. */
    @Transactional(readOnly = true)
    public List<MarcaResponse> listarActivas() {
        return repository.findAllByActivoTrueOrderByNombreAsc().stream().map(mapper::toResponse).toList();
    }
}
