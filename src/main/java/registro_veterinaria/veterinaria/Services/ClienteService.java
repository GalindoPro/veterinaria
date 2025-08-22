package registro_veterinaria.veterinaria.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

import registro_veterinaria.veterinaria.DTOs.ClienteDTO;
import registro_veterinaria.veterinaria.Entities.Cliente;
import registro_veterinaria.veterinaria.Repositories.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // ✅ Listar todos como DTO
    public List<ClienteDTO> listarTodos() {
        return clienteRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    // ✅ Buscar por ID como DTO
    public ClienteDTO buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id).orElse(null);
        return cliente != null ? convertirADTO(cliente) : null;
    }

    // ✅ Guardar entidad
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    // ✅ Actualizar entidad
    public Cliente actualizar(Long id, Cliente clienteActualizado) {
        Cliente clienteExistente = clienteRepository.findById(id).orElse(null);
        if (clienteExistente != null) {
            clienteExistente.setNombre(clienteActualizado.getNombre());
            clienteExistente.setDireccion(clienteActualizado.getDireccion());
            clienteExistente.setTelefono(clienteActualizado.getTelefono());
            clienteExistente.setEmail(clienteActualizado.getEmail()); // ✅ Campo correcto
            return clienteRepository.save(clienteExistente);
        }
        return null;
    }

    // ✅ Eliminar entidad
    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }

    // ✅ Conversión Entity → DTO
    private ClienteDTO convertirADTO(Cliente cliente) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setDireccion(cliente.getDireccion());
        dto.setTelefono(cliente.getTelefono());
        dto.setCorreo(cliente.getEmail()); // ✅ Mapeo correcto
        return dto;
    }
}
