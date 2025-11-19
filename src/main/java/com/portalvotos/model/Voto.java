package com.portalvotos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "votos")
public class Voto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String dniVotante;

    private String candidato;

    private LocalDateTime fecha = LocalDateTime.now();

    private String metadata;

    // getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDniVotante() { return dniVotante; }
    public void setDniVotante(String dniVotante) { this.dniVotante = dniVotante; }
    public String getCandidato() { return candidato; }
    public void setCandidato(String candidato) { this.candidato = candidato; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public String getMetadata() { return metadata; }
    public void setMetadata(String metadata) { this.metadata = metadata; }
}
