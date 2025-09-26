package servicios;

import modelos.Perfil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repositorios.PerfilRepositorio;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilServicio {

    private final PerfilRepositorio perfilRepositorio;

    @Autowired
    public PerfilServicio(PerfilRepositorio perfilRepositorio) {
        this.perfilRepositorio = perfilRepositorio;
    }

    public List<Perfil> obtenerTodos() {
        return perfilRepositorio.findAll();
    }

    public Optional<Perfil> obtenerPorId(Long id) {
        return perfilRepositorio.findById(id);
    }

    public Perfil guardar(Perfil perfil) {
        return perfilRepositorio.save(perfil);
    }

    public void eliminar(Long id) {
        perfilRepositorio.deleteById(id);
    }
}
