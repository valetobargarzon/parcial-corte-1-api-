package com.tienda.pantalones.domain.repository;

import com.tienda.pantalones.domain.model.Pantalon;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface PantalonRepository extends ReactiveCrudRepository<Pantalon, Long> {
    Mono<Boolean> existsByCodigoBarras(String codigoBarras);
}
