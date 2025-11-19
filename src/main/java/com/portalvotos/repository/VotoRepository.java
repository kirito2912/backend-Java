package com.portalvotos.repository;

import com.portalvotos.model.Voto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface VotoRepository extends JpaRepository<Voto, Long> {
    List<Voto> findByFechaBetween(LocalDateTime inicio, LocalDateTime fin);
}
