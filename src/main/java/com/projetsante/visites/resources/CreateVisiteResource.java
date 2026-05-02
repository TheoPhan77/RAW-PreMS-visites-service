package com.projetsante.visites.resources;
import lombok.Data;
import java.util.List;
@Data
public class CreateVisiteResource {
    private Long grossesseId;
    private String patienteId;
    private String professionnelId;
    private String titre;
    private String notes;
    private String dateVisite;
    private List<CreateMesureResource> mesures;
}
