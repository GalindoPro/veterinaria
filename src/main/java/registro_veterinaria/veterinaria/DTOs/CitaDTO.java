package registro_veterinaria.veterinaria.DTOs;

import lombok.Data;

@Data
public class CitaDTO {
    private Long id;
    private String fecha;
    private String hora;
    private String motivo;
    private String estado;
    private String nombreMascota;
    private String nombreCliente;
}
