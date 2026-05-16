package com.examen.mspedidos.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PedidoRequestDto {
    @NotBlank(message = "El cliente no puede estar vacío")
    private String cliente;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Correo inválido")
    private String correoCliente;

    private Long productoId;

    private String nombreProducto;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor que cero")
    private BigDecimal precioUnitario;

    @NotNull(message = "La cantidad es obligatorio")
    @PositiveOrZero(message = "La cantidad debe ser mayor que cero")
    private Integer cantidad;

    private String estado;
}
