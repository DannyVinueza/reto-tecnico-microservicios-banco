package com.reto.cuentas.mapper;

import com.reto.cuentas.dto.ReporteResponseDTO;
import com.reto.cuentas.entity.Movimiento;
import org.springframework.stereotype.Component;

@Component
public class ReporteMapper {
    public ReporteResponseDTO toDTO(Movimiento movimiento){
        if(movimiento == null){
            return null;
        }

        ReporteResponseDTO dto = new ReporteResponseDTO();
        dto.setFecha(movimiento.getFecha());

        if(movimiento.getCuenta() != null){
            dto.setNumeroCuenta(movimiento.getCuenta().getNumeroCuenta());
            dto.setTipo(movimiento.getCuenta().getTipoCuenta());
            dto.setEstado(movimiento.getCuenta().getEstado());

            if(movimiento.getCuenta().getCliente() != null){
                dto.setCliente(movimiento.getCuenta().getCliente().getNombre());
            } else {
                dto.setCliente("Cliente desconocido");
            }
        }

        dto.setSaldoInicial(movimiento.getSaldo().subtract(movimiento.getValor()));
        dto.setMovimiento(movimiento.getValor());
        dto.setSaldoDisponible(movimiento.getSaldo());

        return dto;
    }
}
