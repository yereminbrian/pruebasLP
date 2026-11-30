package pe.edu.upeu.repuestos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Entidad JPA que representa una marca de repuestos. */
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
    /** País donde se originó la marca; puede no conocerse. */
    @Column(name = "pais_origen", length = 60)
    private String paisOrigen;
    /** Estado lógico para conservar el historial. */
    @Column(nullable = false)
    private boolean activo;

    /** Constructor para crear una marca desde el mapper. */
    public Marca(String nombre, String paisOrigen, boolean activo) {
        this.nombre = nombre; this.paisOrigen = paisOrigen; this.activo = activo;
    }
}
