package com.reto.cuentas.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class MovimientoRequestDTO {
    @NotNull (message = "El valor del movimiento es obligatorio")
    private BigDecimal valor;// Valor del movimiento a realizar

    @NotNull(message = "El ID de la cuenta es obligatorio")
    private Long cuentaId;// Id de la cuenta
}
