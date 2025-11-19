package com.portalvotos.controller;

import com.portalvotos.dto.ApiResponse;
import com.portalvotos.model.Eleccion;
import com.portalvotos.repository.EleccionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final EleccionRepository eleccionRepository;

    public AdminController(EleccionRepository eleccionRepository) {
        this.eleccionRepository = eleccionRepository;
    }

    @PostMapping("/eleccion")
    public ResponseEntity<ApiResponse<Eleccion>> crearEleccion(@RequestBody Eleccion e) {
        Eleccion saved = eleccionRepository.save(e);
        return ResponseEntity.ok(new ApiResponse<>(true, "Elección creada", saved));
    }

    @GetMapping("/elecciones")
    public ResponseEntity<ApiResponse<List<Eleccion>>> listar() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Elecciones", eleccionRepository.findAll()));
    }
}
