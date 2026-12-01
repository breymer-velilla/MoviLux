package MoviLux.controller;

import MoviLux.model.Pelicula;
import MoviLux.repository.PeliculaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final PeliculaRepository repository;

    public PeliculaController(PeliculaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Pelicula> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Pelicula obtener(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }

    @PostMapping
    public Pelicula crear(@RequestBody Pelicula pelicula) {
        return repository.save(pelicula);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}