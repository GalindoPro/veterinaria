package registro_veterinaria.veterinaria.Repositories;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import registro_veterinaria.veterinaria.Entities.Membresia;
import registro_veterinaria.veterinaria.Entities.Cliente;

public interface MembresiaRepository extends JpaRepository<Membresia, Long> {
    List<Membresia> findByCliente(Cliente cliente);
    List<Membresia> findByTipoIgnoreCase(String tipo);
    List<Membresia> findByFechaFinAfter(LocalDate fecha);
}
