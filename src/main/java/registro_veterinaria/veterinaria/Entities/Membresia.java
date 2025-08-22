package registro_veterinaria.veterinaria.Entities;

import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Membresia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double precio;
    private boolean activa;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
}
