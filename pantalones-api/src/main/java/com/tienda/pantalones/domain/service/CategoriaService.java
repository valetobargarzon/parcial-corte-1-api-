package com.tienda.pantalones.domain.service;

import com.tienda.pantalones.domain.dto.CategoriaRequest;
import com.tienda.pantalones.domain.dto.CategoriaResponse;
import com.tienda.pantalones.domain.mapper.Mappers;
import com.tienda.pantalones.domain.model.Categoria;
import com.tienda.pantalones.domain.repository.CategoriaRepository;
import com.tienda.pantalones.web.error.NotFoundException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CategoriaService {
    private final CategoriaRepository repo;

    public CategoriaService(CategoriaRepository repo) {
        this.repo = repo;
    }

    public Mono<CategoriaResponse> crear(CategoriaRequest req) {
        return repo.existsByNombreIgnoreCase(req.nombre())
                .flatMap(exists -> exists
                        ? Mono.error(new IllegalArgumentException("La categoría ya existe"))
                        : repo.save(Mappers.toEntity(req)).map(Mappers::toResponse));
    }

    public Flux<CategoriaResponse> listar() {
        return repo.findAll().map(Mappers::toResponse);
    }

    public Mono<Categoria> getById(Long id) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Categoría no encontrada")));
    }
}

