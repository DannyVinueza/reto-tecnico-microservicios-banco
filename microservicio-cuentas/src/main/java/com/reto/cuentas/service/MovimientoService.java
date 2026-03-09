package com.reto.cuentas.service;

import com.reto.cuentas.dto.MovimientoResponseDTO;

import java.math.BigDecimal;

public interface MovimientoService {
    MovimientoResponseDTO registrarMovimiento(Long cuentaId, BigDecimal valorMovimiento);
}
