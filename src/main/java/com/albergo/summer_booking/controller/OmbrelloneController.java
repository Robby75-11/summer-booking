package com.albergo.summer_booking.controller;

import com.albergo.summer_booking.model.Ombrellone;
import com.albergo.summer_booking.service.OmbrelloneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ombrelloni")
@CrossOrigin
public class OmbrelloneController {

    @Autowired
    private OmbrelloneService ombrelloneService;

    // 🔹 CREA
    @PostMapping("/lido/{lidoId}")
    public Ombrellone create(@PathVariable Long lidoId,
                             @RequestBody Ombrellone ombrellone) {
        return ombrelloneService.create(lidoId, ombrellone);
    }

    // 🔹 GET ALL
    @GetMapping
    public List<Ombrellone> getAll() {
        return ombrelloneService.getAll();
    }

    // 🔹 GET BY ID
    @GetMapping("/{id}")
    public Ombrellone getById(@PathVariable Long id) {
        return ombrelloneService.getById(id);
    }

    // 🔹 GET BY LIDO
    @GetMapping("/lido/{lidoId}")
    public List<Ombrellone> getByLido(@PathVariable Long lidoId) {
        return ombrelloneService.getByLido(lidoId);
    }

    // 🔹 UPDATE
    @PutMapping("/{id}")
    public Ombrellone update(@PathVariable Long id,
                             @RequestBody Ombrellone ombrellone) {
        return ombrelloneService.update(id, ombrellone);
    }

    // 🔹 DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        ombrelloneService.delete(id);
    }
}