package es.gimbernat.ejercicio3bloque4.service;

import es.gimbernat.ejercicio3bloque4.model.Torneo;
import es.gimbernat.ejercicio3bloque4.repository.TorneoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TorneoService {

    private final TorneoRepository repository;

    public TorneoService(TorneoRepository repository) {
        this.repository = repository;
    }

    public List<Torneo> findAll() {
        return repository.findAll();
    }

    public Optional<Torneo> findById(Long id) {
        return repository.findById(id);
    }

    public Torneo save(Torneo torneo) {
        return repository.save(torneo);
    }

    public boolean delete(Long id) {
        if(repository.existsById(id)){
            repository.deleteById(id);
            return true;
        }

        return false;
    }
}
