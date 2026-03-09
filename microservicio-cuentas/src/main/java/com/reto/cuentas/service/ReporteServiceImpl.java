package com.reto.cuentas.service;

import com.reto.cuentas.dto.MovimientoResponseDTO;
import com.reto.cuentas.dto.ReporteResponseDTO;
import com.reto.cuentas.entity.Movimiento;
import com.reto.cuentas.mapper.MovimientoMapper;
import com.reto.cuentas.mapper.ReporteMapper;
import com.reto.cuentas.repository.MovimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReporteServiceImpl implements ReporteService{
    private final MovimientoRepository movimientoRepository;
    private final ReporteMapper reporteMapper;
    @Override
    @Transactional(readOnly = true)
    public List<ReporteResponseDTO> generarReporte(LocalDate fechaInicio, LocalDate fechaFin, Long clienteId) {
        List<Movimiento> movimientos = movimientoRepository.findMovimientosPorRangoYCliente(
                fechaInicio.atStartOfDay(),
                fechaFin.atTime(23, 59, 59),
                clienteId
        );

        return movimientos.stream()
                .map(reporteMapper::toDTO)
                .collect(Collectors.toList());
    }
}
