package com.tienda.pantalones.domain.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequest(
        @NotBlank(message = "nombre es obligatorio") String nombre
) {}

