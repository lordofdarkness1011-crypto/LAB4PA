package ec.edu.espe.bookstore_reactive.controller;

import ec.edu.espe.bookstore_reactive.model.Libro;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

@RestController
@RequestMapping("/api/libros")
public class LibroStreamController {

    private final Sinks.Many<Libro> sink;

    public LibroStreamController(Sinks.Many<Libro> sink) {
        this.sink = sink;
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Libro> stream() {
        return sink.asFlux();
    }
}
