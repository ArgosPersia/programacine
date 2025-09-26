package repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import modelos.Perfil;

@Repository
public interface PerfilRepositorio extends JpaRepository<Perfil, Long> {
}
