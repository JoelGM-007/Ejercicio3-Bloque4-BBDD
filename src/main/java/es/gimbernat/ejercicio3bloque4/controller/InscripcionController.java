package es.gimbernat.ejercicio3bloque4.controller;

import es.gimbernat.ejercicio3bloque4.model.Inscripcion;
import es.gimbernat.ejercicio3bloque4.model.Jugador;
import es.gimbernat.ejercicio3bloque4.model.Torneo;
import es.gimbernat.ejercicio3bloque4.repository.InscripcionRepository;
import es.gimbernat.ejercicio3bloque4.repository.JugadorRepository;
import es.gimbernat.ejercicio3bloque4.repository.TorneoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class InscripcionController {

    private JugadorRepository jugadorRepository;
    private TorneoRepository torneoRepository;
    private InscripcionRepository inscripcionRepository;

    public InscripcionController(JugadorRepository jugadorRepository, TorneoRepository torneoRepository, InscripcionRepository inscripcionRepository) {
        this.jugadorRepository = jugadorRepository;
        this.torneoRepository = torneoRepository;
        this.inscripcionRepository = inscripcionRepository;
    }

    // INSCRIBIR JUGADOR
    @PostMapping("/jugadores/{idJugador}/torneos/{idTorneo}")
    public ResponseEntity<String> inscribir(@PathVariable Long idJugador, @PathVariable Long idTorneo) {
        Jugador jugador = jugadorRepository.findById(idJugador).orElse(null);
        Torneo torneo = torneoRepository.findById(idTorneo).orElse(null);

        if (jugador == null || torneo == null) {
            return ResponseEntity.notFound().build();
        }

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setJugador(jugador);
        inscripcion.setTorneo(torneo);

        inscripcionRepository.save(inscripcion);

        return ResponseEntity.ok("Jugador inscrito");
    }

    // BORRAR INSCRIPCIÓN
    @DeleteMapping("/jugadores/{idJugador}/torneos/{idTorneo}")
    public ResponseEntity<String> borrarInscripcion(@PathVariable Long idJugador, @PathVariable Long idTorneo) {
        List<Inscripcion> lista = inscripcionRepository.findAll();

        for (Inscripcion i : lista) {
            if (i.getJugador().getId().equals(idJugador) && i.getTorneo().getId().equals(idTorneo)) {
                inscripcionRepository.delete(i);
                return ResponseEntity.ok("Inscripción eliminada");
            }
        }
        return ResponseEntity.notFound().build();
    }

    // TORNEOS DE UN JUGADOR
    @GetMapping("/jugadores/{id}/torneos")
    public ResponseEntity<List<Torneo>> torneosJugador(@PathVariable Long id) {
        Jugador jugador = jugadorRepository.findById(id).orElse(null);

        if (jugador == null) {
            return ResponseEntity.notFound().build();
        }

        List<Torneo> torneos = new ArrayList<>();
        List<Inscripcion> inscripciones = inscripcionRepository.findAll();

        for (Inscripcion i : inscripciones) {
            if (i.getJugador().getId().equals(id)) {
                torneos.add(i.getTorneo());
            }
        }

        return ResponseEntity.ok(torneos);
    }

    // JUGADORES DE UN TORNEO
    @GetMapping("/torneos/{id}/jugadores")
    public ResponseEntity<List<Jugador>> jugadoresTorneo(@PathVariable Long id) {
        Torneo torneo = torneoRepository.findById(id).orElse(null);

        if (torneo == null) {
            return ResponseEntity.notFound().build();
        }

        List<Jugador> jugadores = new ArrayList<>();
        List<Inscripcion> inscripciones = inscripcionRepository.findAll();

        for (Inscripcion i : inscripciones) {
            if (i.getTorneo().getId().equals(id)) {
                jugadores.add(i.getJugador());
            }
        }

        return ResponseEntity.ok(jugadores);
    }
}