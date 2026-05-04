package com.albergo.summer_booking.controller;

import com.albergo.summer_booking.model.Lido;
import com.albergo.summer_booking.service.LidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lidi")
@CrossOrigin(origins = "*")
public class LidoController {

   @Autowired
    private LidoService lidoService;

    // ➕ CREA LIDO
    @PostMapping
    public Lido createLido(@RequestBody Lido lido) {
        return lidoService.createLido(lido);
    }

    // 📄 LISTA TUTTI I LIDI
    @GetMapping
    public List<Lido> getAllLidi() {
        return lidoService.getAllLidi();
    }

    // 🔍 GET LIDO PER ID
    @GetMapping("/{id}")
    public Lido getLidoById(@PathVariable Long id) {
        return lidoService.getLidoById(id)
                .orElseThrow(() -> new RuntimeException("Lido non trovato"));
    }

    // ✏️ AGGIORNA LIDO
    @PutMapping("/{id}")
    public Lido updateLido(@PathVariable Long id, @RequestBody Lido lido) {
        return lidoService.updateLido(id, lido);
    }

    // ❌ ELIMINA LIDO
    @DeleteMapping("/{id}")
    public void deleteLido(@PathVariable Long id) {
        lidoService.deleteLido(id);
    }
}
