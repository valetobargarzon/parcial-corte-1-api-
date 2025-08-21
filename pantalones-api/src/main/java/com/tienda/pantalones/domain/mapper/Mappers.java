package com.tienda.pantalones.domain.mapper;

import com.tienda.pantalones.domain.dto.CategoriaRequest;
import com.tienda.pantalones.domain.dto.CategoriaResponse;
import com.tienda.pantalones.domain.dto.PantalonRequest;
import com.tienda.pantalones.domain.dto.PantalonResponse;
import com.tienda.pantalones.domain.model.Categoria;
import com.tienda.pantalones.domain.model.Pantalon;

import java.time.LocalDateTime;



public final class Mappers {
    private Mappers(){}

    public static Categoria toEntity(CategoriaRequest req) {
        Categoria c = new Categoria();
        c.setNombre(req.nombre());
        return c;
    }

    public static CategoriaResponse toResponse(Categoria c) {
        return new CategoriaResponse(c.getId(), c.getNombre());
    }

    public static Pantalon toEntity(PantalonRequest req) {
        Pantalon p = new Pantalon();
        copyToEntity(req, p);
        p.setCreatedAt(LocalDateTime.now());
        return p;
    }

    public static void copyToEntity(PantalonRequest req, Pantalon p) {
        p.setModelo(req.modelo());
        p.setTalla(req.talla());
        p.setColor(req.color());
        p.setPrecio(req.precio());
        p.setStock(req.stock());
        p.setCodigoBarras(req.codigoBarras());
        p.setMarca(req.marca());
        p.setCategoriaId(req.categoriaId());
        p.setUpdatedAt(LocalDateTime.now());
    }

    public static PantalonResponse toResponse(Pantalon p) {
        return new PantalonResponse(
                p.getId(), p.getModelo(), p.getTalla(), p.getColor(),
                p.getPrecio(), p.getStock(), p.getCodigoBarras(),
                p.getMarca(), p.getCategoriaId(), p.getCreatedAt(), p.getUpdatedAt()
        );
    }
}


