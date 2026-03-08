package com.reto.clientes.controller;

import com.reto.clientes.dto.ApiResponse;
import com.reto.clientes.dto.ClienteRequestDTO;
import com.reto.clientes.dto.ClienteResponseDTO;
import com.reto.clientes.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {
    private final ClienteService clienteService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClienteResponseDTO>>> listarClientes(){
        List<ClienteResponseDTO> clientes = clienteService.obtenerTodos();

        ApiResponse<List<ClienteResponseDTO>> response = ApiResponse.
                <List<ClienteResponseDTO>>builder()
                .code(HttpStatus.OK.value())
                .message("Clientes obtenidos exitosamente")
                .data(clientes)
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClienteResponseDTO>> obtenerClientePorId(@PathVariable Long id){
        ClienteResponseDTO cliente = clienteService.obtenerPorId(id);

        ApiResponse<ClienteResponseDTO> response = ApiResponse.
                <ClienteResponseDTO>builder()
                .code(HttpStatus.OK.value())
                .message("Cliente obtenido exitosamente")
                .data(cliente)
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ClienteResponseDTO>> crearCliente(@Valid @RequestBody ClienteRequestDTO dto){
        ClienteResponseDTO cliente = clienteService.crear(dto);

        ApiResponse<ClienteResponseDTO> response = ApiResponse.
                <ClienteResponseDTO>builder()
                .code(HttpStatus.CREATED.value())
                .message("Cliente creado correctamente")
                .data(cliente)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ClienteResponseDTO>> actualizarCliente (@PathVariable Long id,
                                                                 @Valid @RequestBody ClienteRequestDTO dto){
        ClienteResponseDTO cliente = clienteService.actualizar(id, dto);

        ApiResponse<ClienteResponseDTO> response = ApiResponse.
                <ClienteResponseDTO>builder()
                .code(HttpStatus.OK.value())
                .message("Cliente actualizado correctamente")
                .data(cliente)
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarCliente(@PathVariable Long id){
        clienteService.eliminar(id);

        ApiResponse<Void> response = ApiResponse.
                <Void>builder()
                .code(HttpStatus.OK.value())
                .message("Cliente eliminado correctamete")
                .data(null)
                .build();

        return ResponseEntity.ok(response);
    }
}
