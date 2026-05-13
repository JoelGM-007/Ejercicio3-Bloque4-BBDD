package es.gimbernat.ejercicio3bloque4.repository;

import es.gimbernat.ejercicio3bloque4.model.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JugadorRepository extends JpaRepository<Jugador, Long> {
}
