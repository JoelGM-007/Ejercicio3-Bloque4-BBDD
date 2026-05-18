package es.gimbernat.ejercicio3bloque4.service;

import es.gimbernat.ejercicio3bloque4.model.Jugador;
import es.gimbernat.ejercicio3bloque4.model.Torneo;
import es.gimbernat.ejercicio3bloque4.repository.JugadorRepository;
import es.gimbernat.ejercicio3bloque4.repository.TorneoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JugadorService {

    private final JugadorRepository repository;
    private final TorneoRepository torneoRepository;

    public JugadorService(JugadorRepository repository, TorneoRepository tRepository) {
        this.repository = repository;
        this.torneoRepository = tRepository;
    }

    public List<Jugador> findAll() {
        return repository.findAll();
    }

    public Optional<Jugador> findById(Long id) {
        return repository.findById(id);
    }

    public Jugador save(Jugador jugador) {
        return repository.save(jugador);
    }

    public boolean delete(Long id) {
        if(repository.existsById(id)){
            repository.deleteById(id);
            return true;
        }

        return false;
    }

    public void inscribir(Long idJugador, Long idTorneo) {
        Jugador jugador = repository.findById(idJugador).orElseThrow();
        Torneo torneo = torneoRepository.findById(idTorneo).orElseThrow();

        if (!jugador.getTorneos().contains(torneo)) {
            jugador.getTorneos().add(torneo);
        }

        if (!torneo.getJugadores().contains(jugador)) {
            torneo.getJugadores().add(jugador);
        }

        repository.save(jugador);
    }

    public void eliminarInscripcion(Long idJugador, Long idTorneo) {
        Jugador jugador = repository.findById(idJugador).orElseThrow();
        Torneo torneo = torneoRepository.findById(idTorneo).orElseThrow();

        jugador.getTorneos().remove(torneo);
        torneo.getJugadores().remove(jugador);

        repository.save(jugador);
    }
}
