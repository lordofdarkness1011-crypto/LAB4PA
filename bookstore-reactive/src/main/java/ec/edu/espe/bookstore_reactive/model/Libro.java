package ec.edu.espe.bookstore_reactive.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("libros")
public record Libro(
    @Id Long id, 
    String titulo, 
    String autor, 
    Double precio, 
    String categoria
) {}
