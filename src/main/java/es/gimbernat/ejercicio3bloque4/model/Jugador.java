package es.gimbernat.ejercicio3bloque4.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="jugadores")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellidos;
    private int edad;
    private String email;
    private int ranking;

    @ManyToMany
    @JoinTable(
            name = "jugadores_torneos",
            joinColumns = @JoinColumn(name = "jugador_id"),
            inverseJoinColumns = @JoinColumn(name = "torneo_id")
    )
    private List<Torneo> torneos = new ArrayList<>();

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public List<Torneo> getTorneos() {
        return torneos;
    }
}
