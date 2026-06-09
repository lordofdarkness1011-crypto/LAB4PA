package ec.edu.espe.bookstore_reactive.service;

import ec.edu.espe.bookstore_reactive.exception.LibroNoEncontradoException;
import ec.edu.espe.bookstore_reactive.model.Libro;
import ec.edu.espe.bookstore_reactive.repository.LibroRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.util.stream.Collectors;

@Slf4j
@Service
public class LibroService {

    private final LibroRepository repository;
    private final Sinks.Many<Libro> sink;

    public LibroService(LibroRepository repository, Sinks.Many<Libro> sink) {
        this.repository = repository;
        this.sink = sink;
    }

    public Flux<Libro> listarTodos() {
        return repository.findAll();
    }

    public Mono<Libro> buscarPorId(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new LibroNoEncontradoException("Libro con ID " + id + " no encontrado")));
    }

    public Flux<Libro> buscarPorCategoria(String categoria) {
        return repository.findByCategoria(categoria)
                .filter(libro -> libro.categoria().equalsIgnoreCase(categoria));
    }

    public Mono<Double> calcularPromedioPrecios() {
        return repository.findAll()
                .collect(Collectors.averagingDouble(Libro::precio));
    }

    public Mono<Libro> guardar(Libro libro) {
        return repository.save(libro)
                .doOnNext(l -> {
                    log.info("Libro guardado: {}", l);
                    sink.tryEmitNext(l);
                })
                .doOnError(e -> log.error("Error al guardar libro", e))
                .onErrorResume(e -> Mono.empty());
    }

    public Mono<Libro> actualizarPrecio(Long id, Double nuevoPrecio) {
        return repository.findById(id)
                .flatMap(libro -> {
                    Libro actualizado = new Libro(libro.id(), libro.titulo(), libro.autor(), nuevoPrecio, libro.categoria());
                    return repository.save(actualizado);
                })
                .onErrorResume(e -> {
                    log.error("Error al actualizar precio", e);
                    return Mono.empty();
                });
    }

    public Mono<Void> eliminar(Long id) {
        return repository.deleteById(id)
                .doOnSuccess(v -> log.info("Libro con ID {} eliminado", id));
    }
}
