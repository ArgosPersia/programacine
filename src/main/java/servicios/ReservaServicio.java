package servicios;

import modelos.Reserva;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repositorios.ReservaRepositorio;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaServicio {

    private final ReservaRepositorio reservaRepositorio;

    @Autowired
    public ReservaServicio(ReservaRepositorio reservaRepositorio) {
        this.reservaRepositorio = reservaRepositorio;
    }

    public List<Reserva> obtenerTodos() {
        return reservaRepositorio.findAll();
    }

    public Optional<Reserva> obtenerPorId(Long id) {
        return reservaRepositorio.findById(id);
    }

    public Reserva guardar(Reserva reserva) {
        return reservaRepositorio.save(reserva);
    }

    public void eliminar(Long id) {
        reservaRepositorio.deleteById(id);
    }
}
