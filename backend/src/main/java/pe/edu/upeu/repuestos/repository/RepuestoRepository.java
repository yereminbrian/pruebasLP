package pe.edu.upeu.repuestos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.upeu.repuestos.entity.Repuesto;
import java.util.List;

/** Consultas de base de datos para repuestos. */
public interface RepuestoRepository extends JpaRepository<Repuesto, Long> {
    /** Busca todos los repuestos activos. */
    List<Repuesto> findAllByActivoTrueOrderByCodigoAsc();
    /** Filtra repuestos activos por marca. */
    List<Repuesto> findAllByActivoTrueAndMarca_IdOrderByCodigoAsc(Long marcaId);
    /** Comprueba código duplicado durante el alta. */
    boolean existsByCodigoIgnoreCase(String codigo);
    /** Comprueba código duplicado al editar, excluyendo el ID actual. */
    boolean existsByCodigoIgnoreCaseAndIdNot(String codigo, Long id);
    /** Impide desactivar una marca que todavía tiene repuestos activos. */
    boolean existsByActivoTrueAndMarca_Id(Long marcaId);
    /** Incluye existencias en cero y las que estén dentro del mínimo solicitado. */
    @Query("SELECT r FROM Repuesto r WHERE r.activo = true AND r.stock <= :minimo ORDER BY r.stock ASC, r.codigo ASC")
    List<Repuesto> findStockBajo(@Param("minimo") Integer minimo);
}
