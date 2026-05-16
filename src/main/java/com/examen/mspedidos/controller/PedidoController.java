package com.examen.mspedidos.controller;

import com.examen.mspedidos.dto.PedidoRequestDto;
import com.examen.mspedidos.entity.Pedido;
import com.examen.mspedidos.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Crear pedido
    @PostMapping
    public Pedido crearPedido(
            @Valid @RequestBody PedidoRequestDto dto) {

        return pedidoService.crearPedido(dto);
    }

    // Listar pedidos
    @GetMapping
    public List<Pedido> listarPedidos() {
        return pedidoService.listarPedidos();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Pedido obtenerPedidoPorId(
            @PathVariable Long id) {

        return pedidoService.obtenerPedidoPorId(id);
    }

    // Actualizar solo estado
    @PatchMapping("/{id}/estado")
    public Pedido actualizarPedido(
            @PathVariable Long id,
            @RequestBody PedidoRequestDto dto) {

        return pedidoService.actualizarPedido(id, dto);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public String eliminarPedido(@PathVariable Long id) {
        pedidoService.eliminarPedido(id);
        return "Pedido eliminado correctamente";
    }
}