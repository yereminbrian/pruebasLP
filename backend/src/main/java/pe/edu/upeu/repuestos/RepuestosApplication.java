package pe.edu.upeu.repuestos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Punto de entrada: inicia Spring y descubre componentes bajo este paquete. */
@SpringBootApplication
public class RepuestosApplication {
    /** Arranca la aplicación web y sus servicios configurados. */
    public static void main(String[] args) {
        SpringApplication.run(RepuestosApplication.class, args);
    }
}
