package pe.edu.upeu.repuestos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.repuestos.entity.Marca;
import java.util.List;

/** Consultas de persistencia para la entidad Marca. */
public interface MarcaRepository extends JpaRepository<Marca, Long> {
    /** Lista marcas activas para filtros y formularios, ordenadas por nombre. */
    List<Marca> findAllByActivoTrueOrderByNombreAsc();
    /** Comprueba si el nombre ya existe al registrar. */
    boolean existsByNombreIgnoreCase(String nombre);
    /** Comprueba duplicidad al editar, excluyendo el ID actual. */
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);
}
