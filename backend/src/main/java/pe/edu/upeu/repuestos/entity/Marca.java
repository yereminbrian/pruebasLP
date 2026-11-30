package pe.edu.upeu.repuestos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Marca existente; la API solo permite consultar marcas activas. */
@Entity
@Table(name = "marcas")
@Getter
@Setter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class Marca {
    /** ID identity generado por Oracle. */
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    /** Nombre único de la marca. */
    @Column(nullable = false, length = 80, unique = true)
    private String nombre;
    /** Estado lógico para conservar el historial. */
    @Column(nullable = false)
    private boolean activo;

}
