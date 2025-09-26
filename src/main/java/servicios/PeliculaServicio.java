package servicios;

import modelos.Pelicula;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repositorios.PeliculaRepositorio;

import java.util.List;
import java.util.Optional;

@Service
public class PeliculaServicio {

    private final PeliculaRepositorio peliculaRepositorio;

    @Autowired
    public PeliculaServicio(PeliculaRepositorio peliculaRepositorio) {
        this.peliculaRepositorio = peliculaRepositorio;
    }

    public List<Pelicula> obtenerTodos() {
        return peliculaRepositorio.findAll();
    }

    public Optional<Pelicula> obtenerPorId(Long id) {
        return peliculaRepositorio.findById(id);
    }

    public Pelicula guardar(Pelicula pelicula) {
        return peliculaRepositorio.save(pelicula);
    }

    public void eliminar(Long id) {
        peliculaRepositorio.deleteById(id);
    }
}
