package com.reto.cuentas.controller;

import com.reto.cuentas.dto.ApiResponse;
import com.reto.cuentas.dto.MovimientoRequestDTO;
import com.reto.cuentas.dto.MovimientoResponseDTO;
import com.reto.cuentas.service.MovimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movimientos")
@RequiredArgsConstructor
public class MovimientoController {
    private final MovimientoService movimientoService;

    @PostMapping
    public ResponseEntity<ApiResponse<MovimientoResponseDTO>> registrarMovimiento(
            @Valid
            @RequestBody
            MovimientoRequestDTO dto){
        MovimientoResponseDTO crearMovimiento = movimientoService.registrarMovimiento(dto.getCuentaId(), dto.getValor());

        ApiResponse<MovimientoResponseDTO> response = ApiResponse.
                <MovimientoResponseDTO>builder()
                .code(HttpStatus.CREATED.value())
                .message("Transacción realizada satisfactoriamente")
                .data(crearMovimiento)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
