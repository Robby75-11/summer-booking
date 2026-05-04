package com.albergo.summer_booking.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Table(name = "ombrelloni")
@Entity
public class Ombrellone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private int numero;
    private int fila;
    private int colonna;

    private Double prezzo;

    @ManyToOne
    @JoinColumn(name = "lido_id")
    private Lido lido;

    @OneToMany(mappedBy = "ombrellone")
    @JsonIgnore
    List<Prenotazione> prenotazioni;


}
