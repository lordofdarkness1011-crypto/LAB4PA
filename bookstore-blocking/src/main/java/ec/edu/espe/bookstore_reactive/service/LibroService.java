package ec.edu.espe.bookstore_reactive.service;

import ec.edu.espe.bookstore_reactive.exception.LibroNoEncontradoException;
import ec.edu.espe.bookstore_reactive.model.Libro;
import ec.edu.espe.bookstore_reactive.repository.LibroRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class LibroService {

    private final LibroRepository repository;

    public LibroService(LibroRepository repository) {
        this.repository = repository;
    }

    public List<Libro> listarTodos() {
        return repository.findAll();
    }

    public Libro buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new LibroNoEncontradoException("Libro con ID " + id + " no encontrado"));
    }

    public List<Libro> buscarPorCategoria(String categoria) {
        return repository.findByCategoria(categoria).stream()
                .filter(libro -> libro.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    public Double calcularPromedioPrecios() {
        return repository.findAll().stream()
                .collect(Collectors.averagingDouble(Libro::getPrecio));
    }

    public Libro guardar(Libro libro) {
        try {
            Libro guardado = repository.save(libro);
            log.info("Libro guardado: {}", guardado);
            return guardado;
        } catch (Exception e) {
            log.error("Error al guardar libro", e);
            return null; // Simulando onErrorResume retornando vacío/nulo
        }
    }

    public Libro actualizarPrecio(Long id, Double nuevoPrecio) {
        try {
            Libro libro = buscarPorId(id);
            libro.setPrecio(nuevoPrecio);
            return repository.save(libro);
        } catch (Exception e) {
            log.error("Error al actualizar precio", e);
            return null;
        }
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
        log.info("Libro con ID {} eliminado", id);
    }
}
