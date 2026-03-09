package com.reto.cuentas.mapper;

import com.reto.cuentas.dto.MovimientoRequestDTO;
import com.reto.cuentas.dto.MovimientoResponseDTO;
import com.reto.cuentas.entity.Cuenta;
import com.reto.cuentas.entity.Movimiento;
import org.springframework.stereotype.Component;

@Component
public class MovimientoMapper {
    public Movimiento toEntity(MovimientoRequestDTO dto, Cuenta cuentaEncontrada){
        if(dto == null){
            return null;
        }

        Movimiento movimiento = new Movimiento();
        movimiento.setValor(dto.getValor());

        movimiento.setCuenta(cuentaEncontrada);

        return movimiento;
    }

    public MovimientoResponseDTO toDTO(Movimiento entidad){
        if(entidad == null){
            return null;
        }

        MovimientoResponseDTO dto = new MovimientoResponseDTO();
        dto.setFecha(entidad.getFecha());
        dto.setTipoMovimiento(entidad.getTipoMovimiento());
        dto.setValor(entidad.getValor());
        dto.setSaldo(entidad.getSaldo());

        if(entidad.getCuenta() != null){
            dto.setNumeroCuenta(entidad.getCuenta().getNumeroCuenta());
            dto.setTipoCuenta(entidad.getCuenta().getTipoCuenta());
            dto.setEstadoCuenta(entidad.getCuenta().getEstado());
        }

        return dto;
    }
}
