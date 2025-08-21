package com.tienda.pantalones.web.controller;

import com.tienda.pantalones.domain.dto.MaletinRequest;
import com.tienda.pantalones.domain.dto.MaletinResponse;
import com.tienda.pantalones.domain.service.MaletinService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/maletines")
public class MaletinController {

    private final MaletinService service;

    public MaletinController(MaletinService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<MaletinResponse> crear(@Valid @RequestBody MaletinRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{id}")
    public Mono<MaletinResponse> actualizar(@PathVariable Long id, @Valid @RequestBody MaletinRequest req) {
        return service.actualizar(id, req);
    }

    @GetMapping("/{id}")
    public Mono<MaletinResponse> obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @GetMapping
    public Flux<MaletinResponse> listar() {
        return service.listar();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> eliminar(@PathVariable Long id) {
        return service.eliminar(id);
    }
}

