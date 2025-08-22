package registro_veterinaria.veterinaria.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import registro_veterinaria.veterinaria.Entities.Cita;
import registro_veterinaria.veterinaria.Entities.Cliente;
import registro_veterinaria.veterinaria.Entities.Mascota;
import java.time.LocalDate;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {
    List<Cita> findByFecha(LocalDate fecha);
    List<Cita> findByCliente(Cliente cliente);
    List<Cita> findByMascota(Mascota mascota);
    List<Cita> findByEstado(String estado);
    List<Cita> findByFechaBetween(LocalDate inicio, LocalDate fin);
}
