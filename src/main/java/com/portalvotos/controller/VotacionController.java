package com.portalvotos.controller;

import com.portalvotos.dto.ApiResponse;
import com.portalvotos.dto.VotoRequest;
import com.portalvotos.model.Voto;
import com.portalvotos.repository.VotoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/votacion")
public class VotacionController {

    private final VotoRepository votoRepository;

    public VotacionController(VotoRepository votoRepository) {
        this.votoRepository = votoRepository;
    }

    @GetMapping("/candidatos")
    public ResponseEntity<ApiResponse<String[]>> candidatos() {
        // placeholder - en real obtener de Eleccion
        String[] candidatos = {"Candidato A", "Candidato B", "Candidato C"};
        return ResponseEntity.ok(new ApiResponse<>(true, "Lista candidatos", candidatos));
    }

    @PostMapping("/votar")
    public ResponseEntity<ApiResponse<Voto>> votar(@RequestBody VotoRequest req) {
        Voto v = new Voto();
        v.setDniVotante(req.getDniVotante());
        v.setCandidato(req.getCandidato());
        v.setFecha(LocalDateTime.now());
        v.setMetadata(req.getMetadata());
        Voto saved = votoRepository.save(v);
        return ResponseEntity.ok(new ApiResponse<>(true, "Voto registrado", saved));
    }

    @GetMapping("/verificar-voto/{dni}")
    public ResponseEntity<ApiResponse<Boolean>> verificar(@PathVariable String dni) {
        // placeholder básico: check any voto with dni
        boolean existe = votoRepository.findAll().stream().anyMatch(v -> dni.equals(v.getDniVotante()));
        return ResponseEntity.ok(new ApiResponse<>(true, "Verificación", existe));
    }
}
