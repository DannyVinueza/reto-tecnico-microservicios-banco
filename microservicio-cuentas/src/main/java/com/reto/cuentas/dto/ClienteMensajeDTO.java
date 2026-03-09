package com.reto.cuentas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ClienteMensajeDTO {
     @JsonProperty("clienteid")
    private Long id;
    private String nombre;
    private Boolean estado;
}
