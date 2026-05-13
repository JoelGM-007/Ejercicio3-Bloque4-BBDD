package es.gimbernat.ejercicio3bloque4.repository;

import es.gimbernat.ejercicio3bloque4.model.Torneo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TorneoRepository extends JpaRepository<Torneo, Long> {
}
