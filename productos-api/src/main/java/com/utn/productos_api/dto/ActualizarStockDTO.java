package com.utn.productos_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(name = "ActualizarStockDTO", description = "DTO para actualizar solo el stock del producto")
public class ActualizarStockDTO {

    @NotNull
    @Min(0)
    @Schema(description = "Nuevo stock (no negativo)", minimum = "0", example = "10", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer stock;

    public ActualizarStockDTO() {}

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}
