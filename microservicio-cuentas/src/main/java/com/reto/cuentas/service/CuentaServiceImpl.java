package com.reto.cuentas.service;

import com.reto.cuentas.dto.CuentaRequestDTO;
import com.reto.cuentas.dto.CuentaResponseDTO;
import com.reto.cuentas.entity.Cliente;
import com.reto.cuentas.entity.Cuenta;
import com.reto.cuentas.mapper.CuentaMapper;
import com.reto.cuentas.repository.ClienteRepository;
import com.reto.cuentas.repository.CuentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CuentaServiceImpl implements CuentaService{
    private final CuentaRepository cuentaRepository;
    private final CuentaMapper cuentaMapper;
    private final ClienteRepository clienteRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CuentaResponseDTO> obtenerTodas() {
        return cuentaRepository.findAll()
                .stream()
                .map(cuentaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CuentaResponseDTO obtenerPorId(Long id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada con ID: " + id));
        return cuentaMapper.toDTO(cuenta);
    }

    @Override
    @Transactional
    public CuentaResponseDTO crear(CuentaRequestDTO dto) {
        if(cuentaRepository.findByNumeroCuenta(dto.getNumeroCuenta()).isPresent()){
            throw new RuntimeException("Ya existe una cuenta con el número: " + dto.getNumeroCuenta());
        }

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no existe, asociado al sistema de cuentas."));

        Cuenta cuenta = cuentaMapper.toEntity(dto);
        cuenta.setCliente(cliente);

        return cuentaMapper.toDTO(cuentaRepository.save(cuenta));
    }

    @Override
    @Transactional
    public CuentaResponseDTO actualizar(Long id, CuentaRequestDTO dto) {
        Cuenta cuentaExistente = cuentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada por ID: " + id));

        cuentaExistente.setNumeroCuenta(dto.getNumeroCuenta());
        cuentaExistente.setTipoCuenta(dto.getTipoCuenta());
        cuentaExistente.setEstado(dto.getEstado());
        cuentaExistente.setSaldoInicial(dto.getSaldoInicial());

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("El nuevo cliente indicado no existe."));
        cuentaExistente.setCliente(cliente);

        return cuentaMapper.toDTO(cuentaRepository.save(cuentaExistente));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if(!cuentaRepository.existsById(id)){
            throw new RuntimeException("Cuenta no econtrada con ID: " + id);
        }

        cuentaRepository.deleteById(id);
    }
}
