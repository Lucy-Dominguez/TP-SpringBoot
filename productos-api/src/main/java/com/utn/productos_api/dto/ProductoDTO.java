package com.utn.productos_api.dto;

import com.utn.productos_api.model.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(name = "ProductoDTO", description = "DTO para crear o actualizar productos")
public class ProductoDTO {

    @NotBlank
    @Size(min = 3, max = 100)
    @Schema(description = "Nombre del producto", minLength = 3, maxLength = 100, example = "Auriculares Bluetooth", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombre;

    @Size(max = 500)
    @Schema(description = "Descripción del producto", maxLength = 500, example = "Auriculares con cancelación de ruido y micrófono")
    private String descripcion;

    @NotNull
    @DecimalMin(value = "0.01")
    @Schema(description = "Precio del producto", minimum = "0.01", example = "1999.99", requiredMode = Schema.RequiredMode.REQUIRED)
    private Double precio;

    @NotNull
    @Min(0)
    @Schema(description = "Stock disponible", minimum = "0", example = "50", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer stock;

    @NotNull
    @Schema(description = "Categoría del producto", example = "ELECTRONICA", requiredMode = Schema.RequiredMode.REQUIRED)
    private Categoria categoria;

    public ProductoDTO() {}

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
