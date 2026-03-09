package com.reto.cuentas.service;

import com.reto.cuentas.dto.MovimientoResponseDTO;
import com.reto.cuentas.dto.ReporteResponseDTO;

import java.time.LocalDate;
import java.util.List;

public interface ReporteService {
    List<ReporteResponseDTO> generarReporte(LocalDate fechaInicio, LocalDate fechaFin, Long clienteId);
}
