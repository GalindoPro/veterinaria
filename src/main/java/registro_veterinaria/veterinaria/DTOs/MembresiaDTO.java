package registro_veterinaria.veterinaria.DTOs;

import lombok.Data;

@Data
public class MembresiaDTO {
    private Long id;
    private String tipo;
    private String fechaInicio;
    private String fechaFin;
    private double precio;
    private boolean activa;
    private String nombreCliente;
}
