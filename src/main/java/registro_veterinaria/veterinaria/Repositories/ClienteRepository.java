package registro_veterinaria.veterinaria.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import registro_veterinaria.veterinaria.Entities.Cliente;
import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    List<Cliente> findByNombreContainingIgnoreCase(String nombre);
    Cliente findByEmail(String email);
}
