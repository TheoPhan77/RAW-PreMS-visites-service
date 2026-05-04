package com.projetsante.visites.resources;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;
@Data
public class CreateVisiteResource {
    private Long grossesseId;
    private String patienteId;
    private String professionnelId;
    private String titre;
    private String creeParId;
    private String creeParNom;
    private String notes;
    private String dateVisite;
    private List<CreateMesureResource> mesures;

    // Examen clinique
    private String saignements;
    private Boolean fievre;
    private BigDecimal febriciteMesure;
    private String ecoulementLiquide;
    private Boolean depigmentationPeau;
    private Integer htaSystolique;
    private Integer htaDiastolique;
    private BigDecimal perimetreBrachial;
    private BigDecimal hauteurUterine;
    private String positionFoetus;
    private Boolean drepanocytose;
    private Boolean diabetePreexistant;
    private String diabetePreexistantGlycemie;
    private Boolean diabeteGestationnel;
    private String diabeteGestionnelDesc;
}
