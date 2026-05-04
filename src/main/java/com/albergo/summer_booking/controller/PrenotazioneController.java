package com.albergo.summer_booking.controller;
import com.albergo.summer_booking.model.Prenotazione;
import com.albergo.summer_booking.model.User;
import com.albergo.summer_booking.repository.UserRepository;
import com.albergo.summer_booking.service.PrenotazioneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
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

    // CREA PRENOTAZIONE
    @PostMapping("/ombrellone/{ombrelloneId}")
    public Prenotazione create(
            @PathVariable Long ombrelloneId,
            @RequestBody Prenotazione prenotazione,
            @AuthenticationPrincipal UserDetails userDetails
    ) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User non trovato"));

        return prenotazioneService.createPrenotazione(
                user,
                ombrelloneId,
                prenotazione
        );
    }

    @GetMapping
    public List<Prenotazione> getAll() {
        return prenotazioneService.getAll();
    }

    @GetMapping("/user")
    public List<Prenotazione> getByUser(@AuthenticationPrincipal User user) {
        return prenotazioneService.getByUser(user.getId());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        prenotazioneService.delete(id);
    }
}