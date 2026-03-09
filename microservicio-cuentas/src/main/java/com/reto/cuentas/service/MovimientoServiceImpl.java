package com.reto.cuentas.service;

import com.reto.cuentas.dto.MovimientoResponseDTO;
import com.reto.cuentas.entity.Cuenta;
import com.reto.cuentas.entity.Movimiento;
import com.reto.cuentas.exception.SaldoNoDisponibleException;
import com.reto.cuentas.mapper.MovimientoMapper;
import com.reto.cuentas.repository.CuentaRepository;
import com.reto.cuentas.repository.MovimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class MovimientoServiceImpl implements MovimientoService{
    private final MovimientoRepository  movimientoRepository;
    private final CuentaRepository cuentaRepository;
    private final MovimientoMapper movimientoMapper;

    @Override
    @Transactional
    public MovimientoResponseDTO registrarMovimiento(Long cuentaId, BigDecimal valorMovimiento) {
        Cuenta cuenta = cuentaRepository.findById(cuentaId)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        BigDecimal nuevoSaldo = cuenta.getSaldoInicial().add(valorMovimiento);

        if(nuevoSaldo.compareTo(BigDecimal.ZERO) < 0){
            throw new SaldoNoDisponibleException("Saldo no disponible");
        }

        cuenta.setSaldoInicial(nuevoSaldo);
        cuentaRepository.save(cuenta);

        Movimiento movimiento = new Movimiento();
        //movimiento.setFecha(LocalDateTime.now());
        movimiento.setValor(valorMovimiento);
        movimiento.setSaldo(nuevoSaldo);
        movimiento.setTipoMovimiento(valorMovimiento.compareTo(BigDecimal.ZERO) > 0 ? "Depósito" : "Retiro");

        movimiento.setCuenta(cuenta);

        Movimiento movimientoAGuardar = movimientoRepository.save(movimiento);

        return movimientoMapper.toDTO(movimientoAGuardar);
    }
}
