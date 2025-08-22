package registro_veterinaria.veterinaria.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

import registro_veterinaria.veterinaria.Entities.Mascota;
import registro_veterinaria.veterinaria.DTOs.MascotaDTO;
import registro_veterinaria.veterinaria.Repositories.MascotaRepository;

@Service
public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    // ✅ Listar todos como DTO
    public List<MascotaDTO> listarTodos() {
        return mascotaRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    // ✅ Buscar por ID como DTO
    public MascotaDTO buscarPorId(Long id) {
        return mascotaRepository.findById(id)
            .map(this::convertirADTO)
            .orElse(null);
    }

    // ✅ Guardar entidad
    public Mascota guardar(Mascota mascota) {
        return mascotaRepository.save(mascota);
    }

    // ✅ Actualizar entidad
    public Mascota actualizar(Long id, Mascota mascotaActualizada) {
        Mascota mascota = mascotaRepository.findById(id).orElse(null);
        if (mascota != null) {
            mascota.setNombre(mascotaActualizada.getNombre());
            mascota.setEspecie(mascotaActualizada.getEspecie());
            mascota.setRaza(mascotaActualizada.getRaza());
            mascota.setCliente(mascotaActualizada.getCliente());
            return mascotaRepository.save(mascota);
        }
        return null;
    }

    // ✅ Eliminar entidad
    public void eliminar(Long id) {
        mascotaRepository.deleteById(id);
    }

    // ✅ Conversión Entity → DTO
    private MascotaDTO convertirADTO(Mascota mascota) {
        MascotaDTO dto = new MascotaDTO();
        dto.setId(mascota.getId());
        dto.setNombre(mascota.getNombre());
        dto.setEspecie(mascota.getEspecie());
        dto.setRaza(mascota.getRaza());
        dto.setNombreCliente(mascota.getCliente().getNombre());
        return dto;
    }
}
