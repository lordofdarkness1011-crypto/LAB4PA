package ec.edu.espe.bookstore_reactive.controller;

import ec.edu.espe.bookstore_reactive.model.Libro;
import ec.edu.espe.bookstore_reactive.service.LibroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    @GetMapping
    public List<Libro> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/categoria/{cat}")
    public List<Libro> buscarPorCategoria(@PathVariable String cat) {
        return service.buscarPorCategoria(cat);
    }

    @GetMapping("/promedio")
    public Double calcularPromedio() {
        return service.calcularPromedioPrecios();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Libro> guardar(@RequestBody Libro libro) {
        Libro guardado = service.guardar(libro);
        if (guardado == null) {
            return ResponseEntity.internalServerError().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PutMapping("/{id}/precio")
    public ResponseEntity<Libro> actualizarPrecio(@PathVariable Long id, @RequestParam Double precio) {
        Libro actualizado = service.actualizarPrecio(id, precio);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
