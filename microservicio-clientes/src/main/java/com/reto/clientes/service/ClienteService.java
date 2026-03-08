package com.reto.clientes.service;

import com.reto.clientes.dto.ClienteRequestDTO;
import com.reto.clientes.dto.ClienteResponseDTO;
import com.reto.clientes.entity.Cliente;

import java.util.List;

public interface ClienteService {
    List<ClienteResponseDTO> obtenerTodos();
    ClienteResponseDTO obtenerPorId(Long id);
    ClienteResponseDTO crear(ClienteRequestDTO cliente);
    ClienteResponseDTO actualizar(Long id, ClienteRequestDTO cliente);

    void eliminar(Long id);
}
