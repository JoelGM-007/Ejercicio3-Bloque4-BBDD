package es.gimbernat.ejercicio3bloque4.controller;

import es.gimbernat.ejercicio3bloque4.model.Jugador;
import es.gimbernat.ejercicio3bloque4.model.Torneo;
import es.gimbernat.ejercicio3bloque4.service.TorneoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/torneos")
public class TorneoController {

    private TorneoService service;

    public TorneoController(TorneoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Torneo> obtenerTodos() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Torneo> obtenerPorId(@PathVariable Long id) {

        Torneo torneo = service.findById(id).orElse(null);

        if (torneo == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(torneo);
    }

    @PostMapping
    public ResponseEntity<Torneo> crear(@RequestBody Torneo torneo) {

        Torneo nuevo = service.save(torneo);

        return ResponseEntity.ok(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Torneo> actualizar(@PathVariable Long id, @RequestBody Torneo torneo) {

        Torneo existe = service.findById(id).orElse(null);

        if (existe == null) {
            return ResponseEntity.notFound().build();
        }

        torneo.setId(id);

        Torneo actualizado = service.save(torneo);

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {

        Torneo torneo = service.findById(id).orElse(null);

        if (torneo == null) {
            return ResponseEntity.notFound().build();
        }

        service.delete(id);
        return ResponseEntity.ok("Torneo eliminado");
    }

    @GetMapping("/{id}/jugadores")
    public List<Jugador> jugadores(@PathVariable Long id) {
        return service.findById(id).orElseThrow().getJugadores();
    }
}
