package repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import modelos.Cliente; // Asegúrate de importar la clase Cliente

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {

}
