package com.reto.cuentas.service;

import com.reto.cuentas.config.RabbitMQConfig;
import com.reto.cuentas.dto.ClienteMensajeDTO;
import com.reto.cuentas.entity.Cliente;
import com.reto.cuentas.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClienteEventListener {
    private final ClienteRepository clienteRepository;
    @RabbitListener(queues = RabbitMQConfig.QUEUE_CLIENTE_CREADO)
    public void recibirMensajesClienteCreado(ClienteMensajeDTO mensajeDTO){
        System.out.println("[Cuentas] Mensaje asíncrono recibido de RabbitMQ: Nuevo Cliente -> "
                + mensajeDTO.getNombre() + "!");

        Cliente clienteServiceCuentas = new Cliente();
        clienteServiceCuentas.setId(mensajeDTO.getId());
        clienteServiceCuentas.setNombre(mensajeDTO.getNombre());
        clienteServiceCuentas.setEstado(mensajeDTO.getEstado());

        clienteRepository.save(clienteServiceCuentas);

        System.out.println("[Cuentas] Cliente replicado exitosamente.");
    }
}
