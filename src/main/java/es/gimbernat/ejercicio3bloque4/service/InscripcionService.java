package es.gimbernat.ejercicio3bloque4.service;

import es.gimbernat.ejercicio3bloque4.model.Inscripcion;
import es.gimbernat.ejercicio3bloque4.repository.InscripcionRepository;
import org.springframework.stereotype.Service;

@Service
public class InscripcionService {

    private final InscripcionRepository repository;

    public InscripcionService(InscripcionRepository repository) {
        this.repository = repository;
    }

    public Inscripcion save(Inscripcion inscripcion) {
        return repository.save(inscripcion);
    }

    public boolean delete(Long id) {
        if(repository.existsById(id)){
            repository.deleteById(id);
            return true;
        }

        return false;
    }
}
