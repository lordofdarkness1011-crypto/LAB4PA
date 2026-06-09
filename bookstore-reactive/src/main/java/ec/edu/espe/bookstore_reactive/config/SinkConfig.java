package ec.edu.espe.bookstore_reactive.config;

import ec.edu.espe.bookstore_reactive.model.Libro;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Sinks;

@Configuration
public class SinkConfig {

    @Bean
    public Sinks.Many<Libro> sink() {
        return Sinks.many().multicast().onBackpressureBuffer();
    }
}
