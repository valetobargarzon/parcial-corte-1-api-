package com.tienda.pantalones.domain.repository;

import com.tienda.pantalones.domain.model.Categoria;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface CategoriaRepository extends ReactiveCrudRepository<Categoria, Long> {
    Mono<Boolean> existsByNombreIgnoreCase(String nombre);
}
