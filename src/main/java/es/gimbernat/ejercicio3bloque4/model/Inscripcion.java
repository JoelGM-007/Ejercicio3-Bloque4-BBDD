package es.gimbernat.ejercicio3bloque4.model;

import jakarta.persistence.*;

@Entity
@Table(name="inscripciones")
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private Jugador jugador;

    @ManyToOne
    @JoinColumn(name = "torneo_id")
    private Torneo torneo;

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public void setTorneo(Torneo torneo) {
        this.torneo = torneo;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Torneo getTorneo() {
        return torneo;
    }
}
