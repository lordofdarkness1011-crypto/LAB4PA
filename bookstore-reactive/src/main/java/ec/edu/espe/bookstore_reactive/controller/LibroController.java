package ec.edu.espe.bookstore_reactive.controller;

import ec.edu.espe.bookstore_reactive.model.Libro;
import ec.edu.espe.bookstore_reactive.service.LibroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Libro> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Libro>> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/categoria/{cat}")
    public Flux<Libro> buscarPorCategoria(@PathVariable String cat) {
        return service.buscarPorCategoria(cat);
    }

    @GetMapping("/promedio")
    public Mono<Double> calcularPromedio() {
        return service.calcularPromedioPrecios();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ResponseEntity<Libro>> guardar(@RequestBody Libro libro) {
        return service.guardar(libro)
                .map(l -> ResponseEntity.status(HttpStatus.CREATED).body(l));
    }

    @PutMapping("/{id}/precio")
    public Mono<ResponseEntity<Libro>> actualizarPrecio(@PathVariable Long id, @RequestParam Double precio) {
        return service.actualizarPrecio(id, precio)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> eliminar(@PathVariable Long id) {
        return service.eliminar(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }
}
