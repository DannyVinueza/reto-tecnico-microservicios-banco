package com.reto.clientes.service;

import com.reto.clientes.config.RabbitMQConfig;
import com.reto.clientes.dto.ClienteRequestDTO;
import com.reto.clientes.dto.ClienteResponseDTO;
import com.reto.clientes.entity.Cliente;
import com.reto.clientes.mapper.ClienteMapper;
import com.reto.clientes.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ClienteServiceImplTest {
    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private ClienteMapper clienteMapper;

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private ClienteServiceImpl clienteService;
    private ClienteRequestDTO requestDTO;
    private Cliente cliente;
    private ClienteResponseDTO responseDTO;

    @BeforeEach
    void setUp(){
        requestDTO = new ClienteRequestDTO();
        requestDTO.setNombre("Test Cliente");
        requestDTO.setIdentificacion("11111111111");

        cliente = new Cliente();
        cliente.setId(10L);
        cliente.setNombre("Test Cliente");

        responseDTO = new ClienteResponseDTO();
        responseDTO.setId(10L);
        responseDTO.setNombre("Test Cliente");
    }

    @Test
    void cuandoSeCreaClienteExitosamente_debeRetornarDtoYEnviarEvento(){
        when(clienteRepository.findByIdentificacion(anyString())).thenReturn(Optional.empty());
        when(clienteMapper.toEntity(any(ClienteRequestDTO.class))).thenReturn(cliente);
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);
        when(clienteMapper.toDTO(any(Cliente.class))).thenReturn(responseDTO);

        ClienteResponseDTO resultado = clienteService.crear(requestDTO);

        assertNotNull(resultado);
        assertEquals("Test Cliente", resultado.getNombre());
        assertEquals(10L, resultado.getId());

        verify(rabbitTemplate, times(1)).convertAndSend(
                eq(RabbitMQConfig.EXCHANGE_NAME),
                eq(RabbitMQConfig.ROUTING_KEY_CREADO),
                eq(responseDTO)
        );
    }
}
