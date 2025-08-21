// src/main/java/com/tienda/pantalones/domain/model/Pantalon.java
package com.tienda.pantalones.domain.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("pantalon")
public class Pantalon {

    @Id
    private Long id;

    @Column("modelo")
    private String modelo;

    @Column("talla")
    private String talla;

    @Column("color")
    private String color;

    @Column("precio")
    private BigDecimal precio;

    @Column("stock")
    private Integer stock;

    @Column("codigo_barras")
    private String codigoBarras;

    @Column("marca")
    private String marca;

    @Column("categoria_id")
    private Long categoriaId;

    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("updated_at")
    private LocalDateTime updatedAt;

    public Pantalon() {}

    public Long getId() { return id; }
    public String getModelo() { return modelo; }
    public String getTalla() { return talla; }
    public String getColor() { return color; }
    public BigDecimal getPrecio() { return precio; }
    public Integer getStock() { return stock; }
    public String getCodigoBarras() { return codigoBarras; }
    public String getMarca() { return marca; }
    public Long getCategoriaId() { return categoriaId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setId(Long id) { this.id = id; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setTalla(String talla) { this.talla = talla; }
    public void setColor(String color) { this.color = color; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public void setStock(Integer stock) { this.stock = stock; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
