package com.utn.productos_api.exception;

public class ProductoNotFoundException extends RuntimeException {
    public ProductoNotFoundException(Long id) {
        super("Producto no encontrado con id=" + id);
    }

    public ProductoNotFoundException(String message) {
        super(message);
    }
}

