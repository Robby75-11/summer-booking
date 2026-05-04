package com.albergo.summer_booking.service;

import com.albergo.summer_booking.model.Lido;
import com.albergo.summer_booking.model.Ombrellone;
import com.albergo.summer_booking.repository.LidoRepository;
import com.albergo.summer_booking.repository.OmbrelloneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OmbrelloneService {

    @Autowired
    private OmbrelloneRepository ombrelloneRepository;

    @Autowired
    private LidoRepository lidoRepository;

    // 🔹 CREA OMBRELLONE
    public Ombrellone create(Long lidoId, Ombrellone ombrellone) {
        Lido lido = lidoRepository.findById(lidoId)
                .orElseThrow(() -> new RuntimeException("Lido non trovato"));

        ombrellone.setLido(lido);
        return ombrelloneRepository.save(ombrellone);
    }

    // 🔹 GET ALL
    public List<Ombrellone> getAll() {
        return ombrelloneRepository.findAll();
    }

    // 🔹 GET BY ID
    public Ombrellone getById(Long id) {
        return ombrelloneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ombrellone non trovato"));
    }

    // 🔹 GET BY LIDO
    public List<Ombrellone> getByLido(Long lidoId) {
        return ombrelloneRepository.findByLidoId(lidoId);
    }

    // 🔹 UPDATE
    public Ombrellone update(Long id, Ombrellone updated) {
        Ombrellone ombrellone = getById(id);

        ombrellone.setNumero(updated.getNumero());
        ombrellone.setFila(updated.getFila());
        ombrellone.setColonna(updated.getColonna());
        ombrellone.setPrezzo(updated.getPrezzo());

        return ombrelloneRepository.save(ombrellone);
    }

    // 🔹 DELETE
    public void delete(Long id) {
        ombrelloneRepository.deleteById(id);
    }
}