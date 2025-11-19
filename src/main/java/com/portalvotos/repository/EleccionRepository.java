package com.portalvotos.repository;

import com.portalvotos.model.Eleccion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EleccionRepository extends JpaRepository<Eleccion, Long> {
}
