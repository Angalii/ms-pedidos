package com.examen.mspedidos.serviceImpl;

import com.examen.mspedidos.dto.PedidoRequestDto;
import com.examen.mspedidos.entity.Pedido;
import com.examen.mspedidos.exception.PedidoNotFoundException;
import com.examen.mspedidos.repository.PedidoRepository;
import com.examen.mspedidos.service.PedidoService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoServiceImpl(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public Pedido crearPedido(PedidoRequestDto dto) {
        BigDecimal total = dto.getPrecioUnitario()
                .multiply(BigDecimal.valueOf(dto.getCantidad()));

        Pedido pedido = Pedido.builder()
                .cliente(dto.getCliente())
                .correoCliente(dto.getCorreoCliente())
                .productoId(dto.getProductoId())
                .nombreProducto(dto.getNombreProducto())
                .precioUnitario(dto.getPrecioUnitario())
                .cantidad(dto.getCantidad())
                .total(total)
                .estado("REGISTRADO")
                .build();

        return pedidoRepository.save(pedido);
    }

    @Override
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    @Override
    public Pedido obtenerPedidoPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new PedidoNotFoundException(id));
    }

    @Override
    public Pedido actualizarPedido(Long id, PedidoRequestDto dto) {
        Pedido pedido = obtenerPedidoPorId(id);
        pedido.setEstado(dto.getEstado());
        return pedidoRepository.save(pedido);
    }

    @Override
    public void eliminarPedido(Long id) {
        Pedido pedido = obtenerPedidoPorId(id);

        pedidoRepository.delete(pedido);
    }
}