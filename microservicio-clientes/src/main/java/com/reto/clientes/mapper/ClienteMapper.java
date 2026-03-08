package com.reto.clientes.mapper;

import com.reto.clientes.dto.ClienteRequestDTO;
import com.reto.clientes.dto.ClienteResponseDTO;
import com.reto.clientes.entity.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {
    public Cliente toEntity(ClienteRequestDTO dto){
        if(dto == null){
            return null;
        }

        Cliente cliente = new Cliente();
        cliente.setNombre(dto.getNombre());
        cliente.setGenero(dto.getGenero());
        cliente.setEdad(dto.getEdad());
        cliente.setIdentificacion(dto.getIdentificacion());
        cliente.setDireccion(dto.getDireccion());
        cliente.setTelefono(dto.getTelefono());

        cliente.setContrasenia(dto.getContrasenia());
        cliente.setEstado(dto.getEstado());

        return cliente;
    }

    public ClienteResponseDTO toDTO(Cliente cliente){
        if(cliente == null){
            return null;
        }

        ClienteResponseDTO dto = new ClienteResponseDTO();

        dto.setId(cliente.getId());

        dto.setNombre(cliente.getNombre());
        dto.setGenero(cliente.getGenero());
        dto.setEdad(cliente.getEdad());
        dto.setIdentificacion(cliente.getIdentificacion());
        dto.setDireccion(cliente.getDireccion());
        dto.setTelefono(cliente.getTelefono());

        dto.setEstado(cliente.getEstado());

        return dto;
    }
}
