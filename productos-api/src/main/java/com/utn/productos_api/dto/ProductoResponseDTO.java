package com.utn.productos_api.dto;

import com.utn.productos_api.model.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ProductoResponseDTO", description = "DTO de respuesta con los datos del producto")
public class ProductoResponseDTO {
    @Schema(description = "Identificador del producto", example = "1")
    private Long id;

    @Schema(description = "Nombre del producto", example = "Auriculares Bluetooth")
    private String nombre;

    @Schema(description = "Descripción del producto", example = "Auriculares con cancelación de ruido y micrófono")
    private String descripcion;

    @Schema(description = "Precio del producto", example = "1999.99")
    private Double precio;

    @Schema(description = "Stock disponible", example = "50")
    private Integer stock;

    @Schema(description = "Categoría del producto", example = "ELECTRONICA")
    private Categoria categoria;

    public ProductoResponseDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}
