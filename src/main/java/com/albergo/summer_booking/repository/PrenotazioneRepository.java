package com.albergo.summer_booking.repository;

import com.albergo.summer_booking.model.Ombrellone;
import com.albergo.summer_booking.model.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PrenotazioneRepository  extends JpaRepository <Prenotazione, Long> {

    List<Prenotazione> findByUserId(Long userId);

    boolean existsByOmbrelloneAndData(Ombrellone ombrellone, LocalDate data);
}
