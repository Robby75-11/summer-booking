package com.albergo.summer_booking.service;

import com.albergo.summer_booking.enumeration.StatoPrenotazione;
import com.albergo.summer_booking.model.Ombrellone;
import com.albergo.summer_booking.model.Prenotazione;
import com.albergo.summer_booking.model.User;
import com.albergo.summer_booking.repository.OmbrelloneRepository;
import com.albergo.summer_booking.repository.PrenotazioneRepository;
import com.albergo.summer_booking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrenotazioneService {

    @Autowired
    private PrenotazioneRepository prenotazioneRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OmbrelloneRepository ombrelloneRepository;

    // 🔹 CREA PRENOTAZIONE
    public Prenotazione createPrenotazione(User user, Long ombrelloneId, Prenotazione prenotazione) {

        Ombrellone ombrellone = ombrelloneRepository.findById(ombrelloneId)
                .orElseThrow(() -> new RuntimeException("Ombrellone non trovato"));

        prenotazione.setUser(user);
        prenotazione.setOmbrellone(ombrellone);
        prenotazione.setStato(StatoPrenotazione.DA_CONFERMARE);

        return prenotazioneRepository.save(prenotazione);
    }
    public List<Prenotazione> getAll() {
        return prenotazioneRepository.findAll();
    }

    public List<Prenotazione> getByUser(Long userId) {
        return prenotazioneRepository.findByUserId(userId);
    }

    public void delete(Long id) {
        prenotazioneRepository.deleteById(id);
    }
}