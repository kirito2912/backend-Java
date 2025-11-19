package com.portalvotos.service;

import com.portalvotos.dto.ExportRequest;
import com.portalvotos.model.ExportHistory;
import com.portalvotos.model.Voto;
import com.portalvotos.repository.ExportHistoryRepository;
import com.portalvotos.repository.VotoRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class ExportService {

    private final VotoRepository votoRepository;
    private final ExportHistoryRepository exportHistoryRepository;

    @Value("${app.exports.dir:python-scripts/exports}")
    private String exportsDir;

    public ExportService(VotoRepository votoRepository, ExportHistoryRepository exportHistoryRepository) {
        this.votoRepository = votoRepository;
        this.exportHistoryRepository = exportHistoryRepository;
    }

    public ExportHistory generarExport(ExportRequest request, String usuario) throws Exception {
        LocalDateTime inicio = request.getFechaInicio() != null ? request.getFechaInicio().atStartOfDay() : LocalDateTime.MIN;
        LocalDateTime fin = request.getFechaFin() != null ? request.getFechaFin().atTime(23,59,59) : LocalDateTime.MAX;

        List<Voto> votos = votoRepository.findByFechaBetween(inicio, fin);

        Files.createDirectories(new File(exportsDir).toPath());
        String nombre = "export_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + "_" + UUID.randomUUID().toString().substring(0,6) + ".csv";
        File out = new File(exportsDir, nombre);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(out))) {
            // cabecera
            bw.write("id,dniVotante,candidato,fecha,metadata\n");
            for (Voto v : votos) {
                String line = String.format("%d,%s,%s,%s,%s\n",
                        v.getId(), safe(v.getDniVotante()), safe(v.getCandidato()), v.getFecha().toString(), safe(v.getMetadata()));
                bw.write(line);
            }
        }

        ExportHistory h = new ExportHistory();
        h.setNombreArchivo(nombre);
        h.setUsuario(usuario);
        h.setEstado("CREADO");
        h.setRutaArchivo(out.getAbsolutePath());
        exportHistoryRepository.save(h);
        return h;
    }

    public File obtenerArchivo(ExportHistory h) {
        if (h == null || h.getRutaArchivo() == null) return null;
        File f = new File(h.getRutaArchivo());
        if (!f.exists()) return null;
        return f;
    }

    private String safe(String s) {
        if (s == null) return "";
        return s.replaceAll("\n", " ").replaceAll(",", " ");
    }
}
