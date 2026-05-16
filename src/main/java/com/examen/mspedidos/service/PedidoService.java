package com.examen.mspedidos.service;

import com.examen.mspedidos.dto.PedidoRequestDto;
import com.examen.mspedidos.entity.Pedido;

import java.util.List;

public interface PedidoService {
    Pedido crearPedido(PedidoRequestDto dto);


    List<Pedido> listarPedidos();

    Pedido obtenerPedidoPorId(Long id);

    Pedido actualizarPedido(Long id, PedidoRequestDto dto);

    void eliminarPedido(Long id);
}
