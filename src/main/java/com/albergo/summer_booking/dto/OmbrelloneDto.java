package com.albergo.summer_booking.dto;

import lombok.Data;

@Data
public class OmbrelloneDto {
    private Long id;

    private int numero;
    private int fila;
    private int colonna;

    private Double prezzo;
    private Long lidoId;
}
