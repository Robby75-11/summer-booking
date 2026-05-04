package com.albergo.summer_booking.service;

import com.albergo.summer_booking.model.Lido;
import com.albergo.summer_booking.repository.LidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LidoService {

    @Autowired
    private LidoRepository lidoRepository;

    // CREATE
    public Lido createLido(Lido lido) {
        return lidoRepository.save(lido);
    }

    // GET ALL
    public List<Lido> getAllLidi() {
        return lidoRepository.findAll();
    }

    // GET BY ID
    public Optional<Lido> getLidoById(Long id) {
        return lidoRepository.findById(id);
    }

    // UPDATE
    public Lido updateLido(Long id, Lido updatedLido) {
        return lidoRepository.findById(id).map(lido -> {
            lido.setNome(updatedLido.getNome());
            lido.setIndirizzo(updatedLido.getIndirizzo());
            lido.setCitta(updatedLido.getCitta());
            return lidoRepository.save(lido);
        }).orElseThrow(() -> new RuntimeException("Lido non trovato"));
    }

    // DELETE
    public void deleteLido(Long id) {
        lidoRepository.deleteById(id);
    }
}