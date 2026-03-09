package com.reto.cuentas.controller;

import com.reto.cuentas.dto.MovimientoRequestDTO;
import com.reto.cuentas.entity.Cliente;
import com.reto.cuentas.entity.Cuenta;
import com.reto.cuentas.repository.ClienteRepository;
import com.reto.cuentas.repository.CuentaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.transaction.annotation.Transactional;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class MovimientoControllerIntegrationTest {// Prueba de integracion
    private ObjectMapper objectMapper = new ObjectMapper();
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private CuentaRepository cuentaRepository;

    private Cuenta cuentaAGuardar;

    @BeforeEach
    void setUp(){
        Cliente cliente = new Cliente();
        cliente.setId(99L);
        cliente.setNombre("Integracion Test");
        cliente.setEstado(true);
        clienteRepository.save(cliente);

        Cuenta cuenta = new Cuenta();
        cuenta.setNumeroCuenta("9999999");
        cuenta.setTipoCuenta("Ahorros");
        cuenta.setSaldoInicial(new BigDecimal("1000.00"));
        cuenta.setEstado(true);
        cuenta.setCliente(cliente);
        cuentaAGuardar = cuentaRepository.save(cuenta);
    }

    @Test
    void cuandoRegistroMovimientoValido_debeRetornar201_yRealizarTransaccion() throws Exception{
        MovimientoRequestDTO requestDTO = new MovimientoRequestDTO();
        requestDTO.setCuentaId(cuentaAGuardar.getId());
        requestDTO.setValor(new BigDecimal("-200.00"));// Se simula que se retira 200 dolares
        mockMvc.perform(post("/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value(201))
                .andExpect(jsonPath("$.message").value("Transacción realizada satisfactoriamente"))
                .andExpect(jsonPath("$.data.valor").value("-200.0"))
                .andExpect(jsonPath("$.data.saldo").value("800.0"));
    }

    @Test
    void cuandoNoHaySaldoSuficiente_debeRetornar400_conMensajeDeError() throws Exception{
        MovimientoRequestDTO requestDTO = new MovimientoRequestDTO();
        requestDTO.setCuentaId(cuentaAGuardar.getId());
        requestDTO.setValor(new BigDecimal("-1500.00"));

        if(objectMapper == null){
            objectMapper = new ObjectMapper();
        }

        mockMvc.perform(post("/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("Saldo no disponible"));
    }
}
