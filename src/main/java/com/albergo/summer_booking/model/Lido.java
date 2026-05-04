package com.albergo.summer_booking.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "lidi")
public class Lido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String indirizzo;
    private String citta;


    @JsonIgnore
    @OneToMany (mappedBy = "lido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ombrellone> ombrelloni;
}
