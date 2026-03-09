package com.reto.cuentas.controller;

import com.reto.cuentas.dto.ApiResponse;
import com.reto.cuentas.dto.MovimientoResponseDTO;
import com.reto.cuentas.dto.ReporteResponseDTO;
import com.reto.cuentas.service.ReporteService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reportes")
@RequiredArgsConstructor
public class ReporteController {
    private final ReporteService reporteService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ReporteResponseDTO>>> generarReporte(
            @RequestParam("fechaInicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam("fechaFin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
            @RequestParam("cliente") Long clienteId
            ){
        List<ReporteResponseDTO> reporte = reporteService.generarReporte(fechaInicio, fechaFin, clienteId);

        ApiResponse<List<ReporteResponseDTO>> response = ApiResponse.
                <List<ReporteResponseDTO>>builder()
                .code(HttpStatus.OK.value())
                .message("Reporte generado exitosamente")
                .data(reporte)
                .build();

        return ResponseEntity.ok().body(response);
    }
}
