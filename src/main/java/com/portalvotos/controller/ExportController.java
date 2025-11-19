package com.portalvotos.controller;

import com.portalvotos.dto.ExportRequest;
import com.portalvotos.dto.ApiResponse;
import com.portalvotos.model.ExportHistory;
import com.portalvotos.repository.ExportHistoryRepository;
import com.portalvotos.service.ExportService;
import com.portalvotos.service.PythonExecutorService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.util.List;

@RestController
@RequestMapping("/api/export")
public class ExportController {

    private final ExportService exportService;
    private final ExportHistoryRepository exportHistoryRepository;
    private final PythonExecutorService pythonExecutorService;

    @Value("${app.exports.dir:python-scripts/exports}")
    private String exportsDir;

    public ExportController(ExportService exportService, ExportHistoryRepository exportHistoryRepository, PythonExecutorService pythonExecutorService) {
        this.exportService = exportService;
        this.exportHistoryRepository = exportHistoryRepository;
        this.pythonExecutorService = pythonExecutorService;
    }

    @PostMapping("/generar")
    public ResponseEntity<ApiResponse<ExportHistory>> generar(@RequestBody ExportRequest request) throws Exception {
        // en un sistema real obtener usuario autenticado
        String usuario = "admin";
        ExportHistory h = exportService.generarExport(request, usuario);
        return ResponseEntity.ok(new ApiResponse<>(true, "Export generado", h));
    }

    @GetMapping("/historial")
    public ResponseEntity<ApiResponse<List<ExportHistory>>> historial() {
        List<ExportHistory> list = exportHistoryRepository.findAll();
        return ResponseEntity.ok(new ApiResponse<>(true, "Historial", list));
    }

    @GetMapping("/descargar/{id}")
    public ResponseEntity<FileSystemResource> descargar(@PathVariable Long id) {
        ExportHistory h = exportHistoryRepository.findById(id).orElse(null);
        if (h == null) return ResponseEntity.notFound().build();
        File f = exportService.obtenerArchivo(h);
        if (f == null) return ResponseEntity.notFound().build();
        FileSystemResource resource = new FileSystemResource(f);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + h.getNombreArchivo() + "\"")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(resource);
    }

    @PostMapping("/procesar/{id}")
    public ResponseEntity<ApiResponse<String>> procesar(@PathVariable Long id, @RequestParam String script) throws Exception {
        ExportHistory h = exportHistoryRepository.findById(id).orElse(null);
        if (h == null) return ResponseEntity.notFound().build();
        File f = exportService.obtenerArchivo(h);
        if (f == null) return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Archivo no disponible", null));

        File exportsDirectory = new File(exportsDir);
        // script path assumed relative to python-scripts/services/
        File scriptFile = new File("python-scripts/services/" + script);
        if (!scriptFile.exists()) return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Script no encontrado", null));

        PythonExecutorService.ProcessResult r = pythonExecutorService.ejecutarScript(null, scriptFile.getAbsolutePath(), List.of(f.getAbsolutePath()), exportsDirectory);
        return ResponseEntity.ok(new ApiResponse<>(true, "Procesamiento terminado", r.output));
    }

}
