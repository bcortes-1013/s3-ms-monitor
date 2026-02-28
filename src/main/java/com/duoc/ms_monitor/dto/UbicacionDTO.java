package com.duoc.ms_monitor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UbicacionDTO {
    private String idBus;
    private String patente;
    private Double latitud;
    private Double longitud;
    private String timestamp;
}