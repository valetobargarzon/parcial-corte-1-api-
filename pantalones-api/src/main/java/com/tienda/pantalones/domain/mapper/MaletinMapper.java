package com.tienda.pantalones.domain.mapper;

import com.tienda.pantalones.domain.dto.MaletinRequest;
import com.tienda.pantalones.domain.dto.MaletinResponse;
import com.tienda.pantalones.domain.model.Maletin;

import java.time.LocalDateTime;

public final class MaletinMapper {
    private MaletinMapper(){}

    public static Maletin toEntity(MaletinRequest req) {
        Maletin m = new Maletin();
        m.setMarca(req.marca());
        m.setPrecio(req.precio());
        m.setCreatedAt(LocalDateTime.now());
        m.setUpdatedAt(LocalDateTime.now());
        return m;
    }

    public static void copyToEntity(MaletinRequest req, Maletin m) {
        m.setMarca(req.marca());
        m.setPrecio(req.precio());
        m.setUpdatedAt(LocalDateTime.now());
    }

    public static MaletinResponse toResponse(Maletin m) {
        return new MaletinResponse(m.getId(), m.getMarca(), m.getPrecio(), m.getCreatedAt(), m.getUpdatedAt());
    }
}

