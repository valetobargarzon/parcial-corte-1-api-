package com.tienda.pantalones.domain.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("maletin")
public class Maletin {
    @Id
    private Long id;

    @Column("marca")  private String marca;
    @Column("precio") private BigDecimal precio;

    @Column("created_at") private LocalDateTime createdAt;
    @Column("updated_at") private LocalDateTime updatedAt;

    public Maletin() {}

    public Long getId() { return id; }
    public String getMarca() { return marca; }
    public BigDecimal getPrecio() { return precio; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setId(Long id) { this.id = id; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}

