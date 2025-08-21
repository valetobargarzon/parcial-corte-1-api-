package com.tienda.pantalones.web.controller;

import com.tienda.pantalones.domain.dto.PantalonRequest;
import com.tienda.pantalones.domain.dto.PantalonResponse;
import com.tienda.pantalones.domain.service.PantalonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/pantalones")
public class PantalonController {

    private final PantalonService service;

    public PantalonController(PantalonService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<PantalonResponse> crear(@Valid @RequestBody PantalonRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{id}")
    public Mono<PantalonResponse> actualizar(@PathVariable Long id, @Valid @RequestBody PantalonRequest req) {
        return service.actualizar(id, req);
    }

    @GetMapping("/{id}")
    public Mono<PantalonResponse> obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> eliminar(@PathVariable Long id) {
        return service.eliminar(id);
    }

    @GetMapping
    public Flux<PantalonResponse> listar(
            @RequestParam(required = false) String modelo,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String talla,
            @RequestParam(required = false) Double minPrecio,
            @RequestParam(required = false) Double maxPrecio,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return service.listar(modelo, color, talla, minPrecio, maxPrecio, page, size, sortBy, direction);
    }
}

