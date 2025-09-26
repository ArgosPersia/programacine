package modelos;

import ayudas.TipoSala;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "sala")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Integer capacidad;

    @Enumerated(EnumType.STRING)
    private TipoSala tipoSala;

    private String ubicacion;
    private Integer numeroPiso;
    private Boolean accesoDiscapacidad;
    private Boolean sonidoDolby;
    private Double anchoPantallaMetros;
    private Double altoPantallaMetros;
    private String observacionesTecnicas;

    @OneToMany(mappedBy = "sala")
    private List<Reserva> reservas;

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public TipoSala getTipoSala() {
        return tipoSala;
    }

    public void setTipoSala(TipoSala tipoSala) {
        this.tipoSala = tipoSala;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Integer getNumeroPiso() {
        return numeroPiso;
    }

    public void setNumeroPiso(Integer numeroPiso) {
        this.numeroPiso = numeroPiso;
    }

    public Boolean getAccesoDiscapacidad() {
        return accesoDiscapacidad;
    }

    public void setAccesoDiscapacidad(Boolean accesoDiscapacidad) {
        this.accesoDiscapacidad = accesoDiscapacidad;
    }

    public Boolean getSonidoDolby() {
        return sonidoDolby;
    }

    public void setSonidoDolby(Boolean sonidoDolby) {
        this.sonidoDolby = sonidoDolby;
    }

    public Double getAnchoPantallaMetros() {
        return anchoPantallaMetros;
    }

    public void setAnchoPantallaMetros(Double anchoPantallaMetros) {
        this.anchoPantallaMetros = anchoPantallaMetros;
    }

    public Double getAltoPantallaMetros() {
        return altoPantallaMetros;
    }

    public void setAltoPantallaMetros(Double altoPantallaMetros) {
        this.altoPantallaMetros = altoPantallaMetros;
    }

    public String getObservacionesTecnicas() {
        return observacionesTecnicas;
    }

    public void setObservacionesTecnicas(String observacionesTecnicas) {
        this.observacionesTecnicas = observacionesTecnicas;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }
}
