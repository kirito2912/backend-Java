package com.portalvotos.controller;

import com.portalvotos.dto.ApiResponse;
import com.portalvotos.model.ExportHistory;
import com.portalvotos.repository.ExportHistoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/resultados")
public class ResultadoController {

    private final ExportHistoryRepository exportHistoryRepository;

    public ResultadoController(ExportHistoryRepository exportHistoryRepository) {
        this.exportHistoryRepository = exportHistoryRepository;
    }

    @GetMapping("/estadisticas/{exportId}")
    public ResponseEntity<ApiResponse<Map<String,Object>>> estadisticas(@PathVariable Long exportId) {
        // placeholder: en real devolver resultados del procesamiento Python
        return ResponseEntity.ok(new ApiResponse<>(true, "Estadísticas no procesadas", Map.of()));
    }

    @GetMapping("/reporte/{exportId}")
    public ResponseEntity<ApiResponse<String>> reporte(@PathVariable Long exportId) {
        // placeholder
        ExportHistory h = exportHistoryRepository.findById(exportId).orElse(null);
        if (h == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(new ApiResponse<>(true, "Reporte no disponible", null));
    }
}
