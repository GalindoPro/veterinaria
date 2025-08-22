package registro_veterinaria.veterinaria.DTOs;

import lombok.Data;

@Data
public class MascotaDTO {
    private Long id;
    private String nombre;
    private String especie;
    private String raza;
    private String fechaNacimiento;
    private String nombreCliente; // Relación con Cliente
}
