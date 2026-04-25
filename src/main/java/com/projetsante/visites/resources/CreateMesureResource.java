package com.projetsante.visites.resources;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class CreateMesureResource {
    private String code;           // ex: POIDS, TAILLE, TENSION, FREQ_CARDIAQUE
    private BigDecimal valeurNum;  // ex: 70.5
    private String valeurTexte;    // ex: "120/80"
    private String unite;          // ex: kg, cm, bpm
}
