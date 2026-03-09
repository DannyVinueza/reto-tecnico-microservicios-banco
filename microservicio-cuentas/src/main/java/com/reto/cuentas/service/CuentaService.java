package com.reto.cuentas.service;

import com.reto.cuentas.dto.CuentaRequestDTO;
import com.reto.cuentas.dto.CuentaResponseDTO;

import java.util.List;

public interface CuentaService {
    List<CuentaResponseDTO> obtenerTodas();
    CuentaResponseDTO obtenerPorId(Long id);
    CuentaResponseDTO crear(CuentaRequestDTO dto);
    CuentaResponseDTO actualizar(Long id, CuentaRequestDTO dto);
    void eliminar(Long id);
}
