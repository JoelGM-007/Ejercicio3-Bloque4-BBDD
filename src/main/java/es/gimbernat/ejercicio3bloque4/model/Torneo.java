package es.gimbernat.ejercicio3bloque4.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="torneos")
public class Torneo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String ciudad;
    private LocalDate fecha;
    private int plazas;

    @ManyToMany(mappedBy = "torneos")
    @JsonIgnore
    private List<Jugador> jugadores = new ArrayList<>();

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }
}
