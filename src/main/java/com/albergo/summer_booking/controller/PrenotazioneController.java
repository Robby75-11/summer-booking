package com.albergo.summer_booking.controller;

import com.albergo.summer_booking.model.Prenotazione;
import com.albergo.summer_booking.model.User;
import com.albergo.summer_booking.repository.UserRepository;
import com.albergo.summer_booking.service.PrenotazioneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prenotazioni")
@CrossOrigin
public class PrenotazioneController {

    @Autowired
    private PrenotazioneService prenotazioneService;

    @Autowired
    private UserRepository userRepository;

    // 🔧 metodo helper per recuperare utente loggato
    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            throw new RuntimeException("Utente non autenticato");
        }

        String email = auth.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User non trovato"));
    }

    // CREA PRENOTAZIONE
    @PostMapping("/ombrellone/{ombrelloneId}")
    public Prenotazione create(
            @PathVariable Long ombrelloneId,
            @RequestBody Prenotazione prenotazione
    ) {
        User user = getCurrentUser();

        return prenotazioneService.createPrenotazione(
                user,
                ombrelloneId,
                prenotazione
        );
    }

    // TUTTE LE PRENOTAZIONI
    @GetMapping
    public List<Prenotazione> getAll() {
        return prenotazioneService.getAll();
    }

    // PRENOTAZIONI UTENTE LOGGATO
    @GetMapping("/user")
    public List<Prenotazione> getByUser() {
        User user = getCurrentUser();
        return prenotazioneService.getByUser(user.getId());
    }

    // ELIMINA PRENOTAZIONE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        prenotazioneService.delete(id);
    }
}