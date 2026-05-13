package es.gimbernat.ejercicio3bloque4.controller;

import es.gimbernat.ejercicio3bloque4.model.Jugador;
import es.gimbernat.ejercicio3bloque4.service.JugadorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jugadores")
public class JugadorController {


    private JugadorService service;

    public JugadorController(JugadorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Jugador> obtenerTodos() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jugador> obtenerPorId(@PathVariable Long id) {

        Jugador jugador = service.findById(id).orElse(null);

        if (jugador == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(jugador);
    }

    @PostMapping
    public ResponseEntity<Jugador> crear(@RequestBody Jugador jugador) {

        Jugador nuevoJugador = service.save(jugador);

        return ResponseEntity.ok(nuevoJugador);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Jugador> actualizar(@PathVariable Long id, @RequestBody Jugador jugador) {

        Jugador jugadorExiste = service.findById(id).orElse(null);

        if (jugadorExiste == null) {
            return ResponseEntity.notFound().build();
        }

        jugador.setId(id);

        Jugador jugadorActualizado = service.save(jugador);

        return ResponseEntity.ok(jugadorActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {

        Jugador jugador = service.findById(id).orElse(null);

        if (jugador == null) {
            return ResponseEntity.notFound().build();
        }

        service.delete(id);
        return ResponseEntity.ok("Jugador eliminado");
    }
}