package com.reto.clientes.service;

import com.reto.clientes.config.RabbitMQConfig;
import com.reto.clientes.dto.ClienteRequestDTO;
import com.reto.clientes.dto.ClienteResponseDTO;
import com.reto.clientes.entity.Cliente;
import com.reto.clientes.mapper.ClienteMapper;
import com.reto.clientes.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService{

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    private final RabbitTemplate rabbitTemplate;
    @Override
    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> obtenerTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(clienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteResponseDTO obtenerPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no econtrado con ID: " + id));
        return clienteMapper.toDTO(cliente);
    }

    @Override
    @Transactional
    public ClienteResponseDTO crear(ClienteRequestDTO clienteDTO) {
        if(clienteRepository.findByIdentificacion(clienteDTO.getIdentificacion()).isPresent()){
            throw new RuntimeException("Ya existe un cliente con la indentificación: " + clienteDTO.getIdentificacion());
        }

        Cliente cliente = clienteMapper.toEntity(clienteDTO);
        Cliente clienteAGuardar = clienteRepository.save(cliente);
        ClienteResponseDTO responseDTO = clienteMapper.toDTO(clienteAGuardar);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE_NAME,
                RabbitMQConfig.ROUTING_KEY_CREADO,
                responseDTO
        );

        return responseDTO;
    }

    @Override
    @Transactional
    public ClienteResponseDTO actualizar(Long id, ClienteRequestDTO clienteDTO) {
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado por ID: " + id));

        clienteExistente.setNombre(clienteDTO.getNombre());
        clienteExistente.setGenero(clienteDTO.getGenero());
        clienteExistente.setEdad(clienteDTO.getEdad());
        clienteExistente.setIdentificacion(clienteDTO.getIdentificacion());
        clienteExistente.setDireccion(clienteDTO.getDireccion());
        clienteExistente.setTelefono(clienteDTO.getTelefono());
        clienteExistente.setContrasenia(clienteDTO.getContrasenia());
        clienteExistente.setEstado(clienteDTO.getEstado());

        Cliente clienteActualizado = clienteRepository.save(clienteExistente);
        return clienteMapper.toDTO(clienteActualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if(!clienteRepository.existsById(id)){
            throw new RuntimeException("Cliente no encontrado con ID: " + id);
        }

        clienteRepository.deleteById(id);
    }
}
