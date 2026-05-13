package es.gimbernat.ejercicio3bloque4.service;

import es.gimbernat.ejercicio3bloque4.model.Jugador;
import es.gimbernat.ejercicio3bloque4.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JugadorService {

    private final JugadorRepository repository;

    public JugadorService(JugadorRepository repository) {
        this.repository = repository;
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
}
