package com.tienda.pantalones.web.controller;

import com.tienda.pantalones.domain.dto.CategoriaRequest;
import com.tienda.pantalones.domain.dto.CategoriaResponse;
import com.tienda.pantalones.domain.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<CategoriaResponse> crear(@Valid @RequestBody CategoriaRequest req) {
        return service.crear(req);
    }

    @GetMapping
    public Flux<CategoriaResponse> listar() {
        return service.listar();
    }
}

