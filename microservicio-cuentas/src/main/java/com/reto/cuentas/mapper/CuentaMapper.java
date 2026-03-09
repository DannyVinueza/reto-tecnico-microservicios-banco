package com.reto.cuentas.mapper;

import com.reto.cuentas.dto.CuentaRequestDTO;
import com.reto.cuentas.dto.CuentaResponseDTO;
import com.reto.cuentas.entity.Cuenta;
import org.springframework.stereotype.Component;

@Component
public class CuentaMapper {
    public Cuenta toEntity(CuentaRequestDTO dto){
        if(dto == null){
            return null;
        }

        Cuenta cuenta = new Cuenta();
        cuenta.setNumeroCuenta(dto.getNumeroCuenta());
        cuenta.setTipoCuenta(dto.getTipoCuenta());
        cuenta.setSaldoInicial(dto.getSaldoInicial());
        cuenta.setEstado(dto.getEstado());

        return cuenta;
    }

    public CuentaResponseDTO toDTO(Cuenta entidad){
        if(entidad == null){
            return null;
        }

        CuentaResponseDTO dto = new CuentaResponseDTO();
        dto.setId(entidad.getId());
        dto.setNumeroCuenta(entidad.getNumeroCuenta());
        dto.setTipoCuenta(entidad.getTipoCuenta());
        dto.setSaldoInicial(entidad.getSaldoInicial());
        dto.setEstado(entidad.getEstado());

        if(entidad.getCliente() != null){
            dto.setClienteId(entidad.getCliente().getId());
        }
        return dto;
    }
}
