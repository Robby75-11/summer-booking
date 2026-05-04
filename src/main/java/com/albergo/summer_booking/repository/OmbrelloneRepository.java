package com.albergo.summer_booking.repository;

import com.albergo.summer_booking.model.Ombrellone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OmbrelloneRepository extends JpaRepository <Ombrellone, Long> {
    List<Ombrellone> findByLidoId(Long lidoId);
}
