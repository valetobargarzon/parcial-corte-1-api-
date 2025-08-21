package com.tienda.pantalones.domain.service;

import com.tienda.pantalones.domain.dto.PantalonRequest;
import com.tienda.pantalones.domain.dto.PantalonResponse;
import com.tienda.pantalones.domain.mapper.Mappers;
import com.tienda.pantalones.domain.model.Pantalon;
import com.tienda.pantalones.domain.repository.PantalonRepository;
import com.tienda.pantalones.web.error.NotFoundException;
import org.springframework.data.domain.Sort;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
public class PantalonService {

    private final PantalonRepository repo;
    private final CategoriaService categoriaService;
    private final R2dbcEntityTemplate template;

    public PantalonService(PantalonRepository repo,
                           CategoriaService categoriaService,
                           R2dbcEntityTemplate template) {
        this.repo = repo;
        this.categoriaService = categoriaService;
        this.template = template;
    }

    public Mono<PantalonResponse> crear(PantalonRequest req) {
        return categoriaService.getById(req.categoriaId())
                .then(repo.existsByCodigoBarras(req.codigoBarras()))
                .flatMap(exists -> exists
                        ? Mono.error(new IllegalArgumentException("codigoBarras ya existe"))
                        : repo.save(Mappers.toEntity(req)).map(Mappers::toResponse));
    }

    public Mono<PantalonResponse> actualizar(Long id, PantalonRequest req) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Pantalón no encontrado")))
                .zipWith(categoriaService.getById(req.categoriaId()))
                .map(tuple -> tuple.getT1())
                .flatMap(p -> {
                    Mappers.copyToEntity(req, p);
                    return repo.save(p);
                })
                .map(Mappers::toResponse);
    }

    public Mono<PantalonResponse> obtener(Long id) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Pantalón no encontrado")))
                .map(Mappers::toResponse);
    }

    public Mono<Void> eliminar(Long id) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Pantalón no encontrado")))
                .flatMap(repo::delete);
    }

    public Flux<PantalonResponse> listar(
            String modelo, String color, String talla,
            Double minPrecio, Double maxPrecio,
            int page, int size, String sortBy, String direction) {

        Criteria criteria = Criteria.empty();

        if (modelo != null && !modelo.isBlank()) {
            criteria = criteria.and("modelo").like("%" + modelo + "%");
        }
        if (color != null && !color.isBlank()) {
            criteria = criteria.and("color").like("%" + color + "%");
        }
        if (talla != null && !talla.isBlank()) {
            criteria = criteria.and("talla").is(talla);
        }
        if (minPrecio != null) {
            criteria = criteria.and("precio").greaterThanOrEquals(BigDecimal.valueOf(minPrecio));
        }
        if (maxPrecio != null) {
            criteria = criteria.and("precio").lessThanOrEquals(BigDecimal.valueOf(maxPrecio));
        }

        Sort sort = Sort.by(
                (direction != null && direction.equalsIgnoreCase("desc")) ? Sort.Direction.DESC : Sort.Direction.ASC,
                (sortBy == null || sortBy.isBlank()) ? "id" : sortBy
        );

        long offset = (long) page * size;

        Query q = Query.query(criteria).sort(sort).limit(size).offset(offset);

        return template.select(q, Pantalon.class).map(Mappers::toResponse);
    }
}

