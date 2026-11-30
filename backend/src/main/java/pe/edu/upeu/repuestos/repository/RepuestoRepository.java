package pe.edu.upeu.repuestos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.upeu.repuestos.entity.Repuesto;
import java.util.List;

/** Consultas de base de datos para repuestos. */
public interface RepuestoRepository extends JpaRepository<Repuesto, Long> {
    /** Busca todos los repuestos activos. */
    List<Repuesto> findAllByActivoTrueOrderByNombreAsc();
    /** Filtra repuestos activos por marca. */
    List<Repuesto> findAllByActivoTrueAndMarca_IdOrderByNombreAsc(Long marcaId);
    /** Comprueba código duplicado durante el alta. */
    boolean existsByCodigo(String codigo);
    /** Comprueba código duplicado al editar, excluyendo el ID actual. */
    boolean existsByCodigoAndIdNot(String codigo, Long id);
    /** Impide desactivar una marca que todavía tiene repuestos activos. */
    boolean existsByActivoTrueAndMarca_Id(Long marcaId);
    /** Busca repuestos con existencias positivas por debajo del límite. */
    @Query("SELECT r FROM Repuesto r WHERE r.activo = true AND r.stock > 0 AND r.stock < :limite ORDER BY r.stock ASC")
    List<Repuesto> findStockBajo(@Param("limite") Integer limite);
}
