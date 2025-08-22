package registro_veterinaria.veterinaria.Controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import registro_veterinaria.veterinaria.Entities.Membresia;
import registro_veterinaria.veterinaria.Entities.Cliente;
import registro_veterinaria.veterinaria.DTOs.MembresiaDTO;
import registro_veterinaria.veterinaria.Services.MembresiaService;

@RestController
@RequestMapping("/api/membresias")
@CrossOrigin(origins = "*")
public class MembresiaController {

    @Autowired
    private MembresiaService service;

    // ✅ Devuelve DTOs
    @GetMapping
    public List<MembresiaDTO> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public MembresiaDTO buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Membresia guardar(@RequestBody Membresia m) {
        return service.guardar(m);
    }

    @PutMapping("/{id}")
    public Membresia actualizar(@PathVariable Long id, @RequestBody Membresia nuevo) {
        return service.actualizar(id, nuevo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    // ✅ Endpoints personalizados actualizados
    @GetMapping("/cliente")
    public List<MembresiaDTO> buscarPorCliente(@RequestBody Cliente cliente) {
        return service.buscarPorClienteDTO(cliente);
    }

    @GetMapping("/activas")
    public List<MembresiaDTO> buscarActivas() {
        return service.buscarActivasDTO();
    }

    @GetMapping("/tipo/{tipo}")
    public List<MembresiaDTO> buscarPorTipo(@PathVariable String tipo) {
        return service.buscarPorTipoDTO(tipo);
    }
}
