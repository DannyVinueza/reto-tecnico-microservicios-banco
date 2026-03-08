package com.reto.clientes.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ClienteRequestDTO {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    @NotBlank(message = "El género es obligatorio")
    private String genero;
    @NotNull(message = "La edad es obligatoria")
    @Min(value = 18, message = "El cliente debe ser mayor de edad")
    private Integer edad;
    @NotBlank(message = "La identificación es obligatoria")
    private String identificacion;
    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;
    @NotBlank(message = "El télefono es obligatorio")
    private String telefono;
    @NotBlank(message = "La contraseña es obligatoria")
    private String contrasenia;
    @NotNull(message = "El estado no puede ser nulo")
    private Boolean estado;
}
