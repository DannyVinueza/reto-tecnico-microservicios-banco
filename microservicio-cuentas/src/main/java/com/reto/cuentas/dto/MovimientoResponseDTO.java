package com.reto.cuentas.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class MovimientoResponseDTO {
    private LocalDateTime fecha;
    private String tipoMovimiento;
    private BigDecimal valor;
    private BigDecimal saldo;

    private String numeroCuenta;
    private String tipoCuenta;
    private Boolean estadoCuenta;
    private String cliente;
}
