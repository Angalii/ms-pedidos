package com.examen.mspedidos.exception;

public class PedidoNotFoundException extends RuntimeException{
    public PedidoNotFoundException(Long id) {
        super("No existe un pedido con el ID " + id);
    }
}
