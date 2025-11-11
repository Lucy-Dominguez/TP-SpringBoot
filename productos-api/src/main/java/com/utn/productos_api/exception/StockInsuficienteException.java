package com.utn.productos_api.exception;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException() {
        super("Stock insuficiente para realizar la operación");
    }

    public StockInsuficienteException(String message) {
        super(message);
    }
}

