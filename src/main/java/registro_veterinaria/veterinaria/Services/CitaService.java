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
        Cita cita = citaRepository.findById(id).orElse(null);
        if (cita != null) {
            cita.setFecha(citaActualizada.getFecha());
            cita.setHora(citaActualizada.getHora());
            cita.setMotivo(citaActualizada.getMotivo());
            cita.setEstado(citaActualizada.getEstado());
            cita.setMascota(citaActualizada.getMascota());
            cita.setCliente(citaActualizada.getCliente());
            return citaRepository.save(cita);
        }
        return null;
    }

    public void eliminar(Long id) {
        citaRepository.deleteById(id);
    }

    private CitaDTO convertirADTO(Cita cita) {
        CitaDTO dto = new CitaDTO();
        dto.setId(cita.getId());
        dto.setFecha(cita.getFecha().toString());
        dto.setHora(cita.getHora().toString());
        dto.setMotivo(cita.getMotivo());
        dto.setEstado(cita.getEstado());
        dto.setNombreMascota(cita.getMascota().getNombre());
        dto.setNombreCliente(cita.getCliente().getNombre());
        return dto;
    }
}
