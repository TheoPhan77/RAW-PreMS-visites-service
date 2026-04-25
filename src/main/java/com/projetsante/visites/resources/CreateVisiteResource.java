package com.projetsante.visites.resources;

import lombok.Data;
import java.util.List;

@Data
public class CreateVisiteResource {
    private Long grossesseId;
    private String notes;
    private List<CreateMesureResource> mesures;
}
