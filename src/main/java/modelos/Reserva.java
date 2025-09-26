package modelos;

import ayudas.EstadoReserva;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reserva")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigoReserva;
    private LocalDateTime fechaHora;
    private Integer cantidadBoletos;
    private Double precioUnitario;
    private Double total;
    private String metodoPago;
    private String asientos;

    @Enumerated(EnumType.STRING)
    private EstadoReserva estado;

    private String canalVenta;
    private String notas;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "pelicula_id")
    private Pelicula pelicula;

    @ManyToOne
    @JoinColumn(name = "sala_id")
    private Sala sala;
}
