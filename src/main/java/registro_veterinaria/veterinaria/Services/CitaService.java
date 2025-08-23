package registro_veterinaria.veterinaria.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

import registro_veterinaria.veterinaria.DTOs.CitaDTO;
import registro_veterinaria.veterinaria.Entities.Cita;
import registro_veterinaria.veterinaria.Repositories.CitaRepository;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    public List<CitaDTO> listarTodos() {
        return citaRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    public CitaDTO buscarPorId(Long id) {
        return citaRepository.findById(id)
            .map(this::convertirADTO)
            .orElse(null);
    }

    public Cita guardar(Cita cita) {
        return citaRepository.save(cita);
    }

    public Cita actualizar(Long id, Cita citaActualizada) {
        return citaRepository.findById(id).map(cita -> {
            if (citaActualizada.getMascota() == null || citaActualizada.getCliente() == null) {
                throw new IllegalArgumentException("Mascota y Cliente son obligatorios");
            }

            cita.setFecha(citaActualizada.getFecha());
            cita.setHora(citaActualizada.getHora());
            cita.setMotivo(citaActualizada.getMotivo());
            cita.setEstado(citaActualizada.getEstado());
            cita.setMascota(citaActualizada.getMascota());
            cita.setCliente(citaActualizada.getCliente());
            return citaRepository.save(cita);
        }).orElse(null);
    }

    public boolean eliminar(Long id) {
        if (citaRepository.existsById(id)) {
            citaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private CitaDTO convertirADTO(Cita cita) {
        CitaDTO dto = new CitaDTO();
        dto.setId(cita.getId());
        dto.setFecha(cita.getFecha() != null ? cita.getFecha().toString() : "Sin fecha");
        dto.setHora(cita.getHora() != null ? cita.getHora().toString() : "Sin hora");
        dto.setMotivo(cita.getMotivo());
        dto.setEstado(cita.getEstado());

        dto.setNombreMascota(
            cita.getMascota() != null && cita.getMascota().getNombre() != null
                ? cita.getMascota().getNombre()
                : "Sin mascota"
        );

        dto.setNombreCliente(
            cita.getCliente() != null && cita.getCliente().getNombre() != null
                ? cita.getCliente().getNombre()
                : "Sin cliente"
        );

        return dto;
    }
}
