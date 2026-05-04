package com.albergo.summer_booking.model;

import com.albergo.summer_booking.enumeration.StatoPrenotazione;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Table(name = "prenotazioni")
@Entity
public class Prenotazione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "ombrellone_id")
    private Ombrellone ombrellone;

    @Enumerated(EnumType.STRING)
    private StatoPrenotazione stato;
}
