package com.portalvotos.dto;

import java.time.LocalDate;

public class ExportRequest {
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String formato; // csv, json (por ahora csv)
    private boolean incluirMetadata;

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }
    public boolean isIncluirMetadata() { return incluirMetadata; }
    public void setIncluirMetadata(boolean incluirMetadata) { this.incluirMetadata = incluirMetadata; }
}
