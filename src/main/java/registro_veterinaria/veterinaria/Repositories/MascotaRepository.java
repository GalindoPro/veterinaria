package registro_veterinaria.veterinaria.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import registro_veterinaria.veterinaria.Entities.Mascota;
import registro_veterinaria.veterinaria.Entities.Cliente;
import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    List<Mascota> findByEspecie(String especie);
    List<Mascota> findByCliente(Cliente cliente);
    List<Mascota> findByNombreContainingIgnoreCase(String nombre);
}
