package com.portalvotos.dto;

public class VotoRequest {
    private String dniVotante;
    private String candidato;
    private String metadata;
    public String getDniVotante() { return dniVotante; }
    public void setDniVotante(String dniVotante) { this.dniVotante = dniVotante; }
    public String getCandidato() { return candidato; }
    public void setCandidato(String candidato) { this.candidato = candidato; }
    public String getMetadata() { return metadata; }
    public void setMetadata(String metadata) { this.metadata = metadata; }
}
