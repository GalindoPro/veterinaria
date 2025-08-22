package registro_veterinaria.veterinaria.Services;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import registro_veterinaria.veterinaria.Entities.Membresia;
import registro_veterinaria.veterinaria.Entities.Cliente;
import registro_veterinaria.veterinaria.DTOs.MembresiaDTO;
import registro_veterinaria.veterinaria.Repositories.MembresiaRepository;

@Service
public class MembresiaService {

    @Autowired
    private MembresiaRepository membresiaRepository;

    // ✅ Listar todos como DTO
    public List<MembresiaDTO> listarTodos() {
        return membresiaRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    // ✅ Buscar por ID como DTO
    public MembresiaDTO buscarPorId(Long id) {
        return membresiaRepository.findById(id)
            .map(this::convertirADTO)
            .orElse(null);
    }

    // ✅ Guardar entidad
    public Membresia guardar(Membresia membresia) {
        return membresiaRepository.save(membresia);
    }

    // ✅ Actualizar entidad
    public Membresia actualizar(Long id, Membresia nuevo) {
        Membresia existente = membresiaRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setTipo(nuevo.getTipo());
            existente.setFechaInicio(nuevo.getFechaInicio());
            existente.setFechaFin(nuevo.getFechaFin());
            existente.setPrecio(nuevo.getPrecio());
            existente.setActiva(nuevo.isActiva());
            existente.setCliente(nuevo.getCliente());
            return membresiaRepository.save(existente);
        }
        return null;
    }

    // ✅ Eliminar entidad
    public void eliminar(Long id) {
        membresiaRepository.deleteById(id);
    }

    // ✅ Filtros personalizados con DTOs
    public List<MembresiaDTO> buscarPorClienteDTO(Cliente cliente) {
        return membresiaRepository.findByCliente(cliente).stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    public List<MembresiaDTO> buscarActivasDTO() {
        return membresiaRepository.findByFechaFinAfter(java.time.LocalDate.now()).stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    public List<MembresiaDTO> buscarPorTipoDTO(String tipo) {
        return membresiaRepository.findByTipoIgnoreCase(tipo).stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    // ✅ Conversión Entity → DTO
    private MembresiaDTO convertirADTO(Membresia membresia) {
        MembresiaDTO dto = new MembresiaDTO();
        dto.setId(membresia.getId());
        dto.setTipo(membresia.getTipo());
        dto.setFechaInicio(membresia.getFechaInicio().toString());
        dto.setFechaFin(membresia.getFechaFin().toString());
        dto.setPrecio(membresia.getPrecio());
        dto.setActiva(membresia.isActiva());
        dto.setNombreCliente(membresia.getCliente().getNombre());
        return dto;
    }
}
