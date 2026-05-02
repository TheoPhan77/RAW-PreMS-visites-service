package com.projetsante.visites.resources;
import lombok.Data;
@Data
public class CreateVisiteResource {
    private Long grossesseId;
    private String patienteId;    // id_personne_concernee en BDD V5
    private String professionnelId;
    private String notes;
}
