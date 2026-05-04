package com.albergo.summer_booking.dto;

import com.albergo.summer_booking.enumeration.StatoPrenotazione;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PrenotazioneDto {
    private Long id;

    private LocalDate data;

    private Long userId;

    private Long ombrelloneId;

    private StatoPrenotazione stato;
}
