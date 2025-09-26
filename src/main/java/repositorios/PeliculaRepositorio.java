package repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import modelos.Pelicula;

@Repository
public interface PeliculaRepositorio extends JpaRepository<Pelicula, Long> {
}
