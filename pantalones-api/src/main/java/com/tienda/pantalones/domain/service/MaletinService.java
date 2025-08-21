package com.tienda.pantalones.domain.service;

import com.tienda.pantalones.domain.dto.MaletinRequest;
import com.tienda.pantalones.domain.dto.MaletinResponse;
import com.tienda.pantalones.domain.mapper.MaletinMapper;
import com.tienda.pantalones.domain.model.Maletin;
import com.tienda.pantalones.domain.repository.MaletinRepository;
import com.tienda.pantalones.web.error.NotFoundException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class MaletinService {

    private final MaletinRepository repo;

    public MaletinService(MaletinRepository repo) {
        this.repo = repo;
    }

    public Mono<MaletinResponse> crear(MaletinRequest req) {
        return repo.save(MaletinMapper.toEntity(req)).map(MaletinMapper::toResponse);
    }

    public Mono<MaletinResponse> actualizar(Long id, MaletinRequest req) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Maletín no encontrado")))
                .flatMap(m -> { MaletinMapper.copyToEntity(req, m); return repo.save(m); })
                .map(MaletinMapper::toResponse);
    }

    public Mono<MaletinResponse> obtener(Long id) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Maletín no encontrado")))
                .map(MaletinMapper::toResponse);
    }

    public Flux<MaletinResponse> listar() {
        return repo.findAll().map(MaletinMapper::toResponse);
    }

    public Mono<Void> eliminar(Long id) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Maletín no encontrado")))
                .flatMap(repo::delete);
    }
}
