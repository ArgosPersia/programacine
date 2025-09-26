package repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import modelos.Sala;

@Repository
public interface SalaRepositorio extends JpaRepository<Sala, Long> {
}
