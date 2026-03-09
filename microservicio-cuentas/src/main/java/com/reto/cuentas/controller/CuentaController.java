package com.reto.cuentas.controller;

import com.reto.cuentas.dto.ApiResponse;
import com.reto.cuentas.dto.CuentaRequestDTO;
import com.reto.cuentas.dto.CuentaResponseDTO;
import com.reto.cuentas.service.CuentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
@RequiredArgsConstructor
public class CuentaController {
    private final CuentaService cuentaService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CuentaResponseDTO>>> listarCuentas(){
        List<CuentaResponseDTO> cuentas = cuentaService.obtenerTodas();

        ApiResponse<List<CuentaResponseDTO>> response = ApiResponse.
                <List<CuentaResponseDTO>>builder()
                .code(HttpStatus.OK.value())
                .message("Cuentas obtenidas exitosamente")
                .data(cuentas)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CuentaResponseDTO>> obtenerCuentaPorId(@PathVariable Long id){
        CuentaResponseDTO cuenta = cuentaService.obtenerPorId(id);
        ApiResponse<CuentaResponseDTO> response = ApiResponse.
                <CuentaResponseDTO>builder()
                .code(HttpStatus.OK.value())
                .message("Cuenta obtenida exitosamente")
                .data(cuenta)
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CuentaResponseDTO>> crearCuenta(@Valid @RequestBody CuentaRequestDTO dto){
        CuentaResponseDTO cuentaCreada = cuentaService.crear(dto);

        ApiResponse<CuentaResponseDTO> response = ApiResponse.
                <CuentaResponseDTO>builder()
                .code(HttpStatus.CREATED.value())
                .data(cuentaCreada)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CuentaResponseDTO>> actualizarCuenta(@PathVariable Long id,
                                                                           @Valid @RequestBody CuentaRequestDTO dto){
        CuentaResponseDTO cuentaActualizada = cuentaService.actualizar(id, dto);

        ApiResponse<CuentaResponseDTO> response = ApiResponse.
                <CuentaResponseDTO>builder()
                .code(HttpStatus.OK.value())
                .message("Cuenta actualizada correctamente")
                .data(cuentaActualizada)
                .build();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarCuenta(@PathVariable Long id){
        cuentaService.eliminar(id);

        ApiResponse<Void> response = ApiResponse.
                <Void>builder()
                .code(HttpStatus.OK.value())
                .message("Cuenta eliminidad correctamente")
                .data(null)
                .build();

        return ResponseEntity.ok(response);
    }
}
