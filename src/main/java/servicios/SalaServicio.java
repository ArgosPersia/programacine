package servicios;

import modelos.Sala;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repositorios.SalaRepositorio;

import java.util.List;
import java.util.Optional;

@Service
public class SalaServicio {

    private final SalaRepositorio salaRepositorio;

    @Autowired
    public SalaServicio(SalaRepositorio salaRepositorio) {
        this.salaRepositorio = salaRepositorio;
    }

    public List<Sala> obtenerTodos() {
        return salaRepositorio.findAll();
    }

    public Optional<Sala> obtenerPorId(Long id) {
        return salaRepositorio.findById(id);
    }

    public Sala guardar(Sala sala) {
        return salaRepositorio.save(sala);
    }

    public void eliminar(Long id) {
        salaRepositorio.deleteById(id);
    }
}
