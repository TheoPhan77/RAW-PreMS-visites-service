package com.projetsante.visites.resources;
import lombok.Data;
import java.math.BigDecimal;
@Data
public class CreateMesureResource {
    private String code;
    private BigDecimal valeurNum;
    private String valeurTexte;
    private String unite;
}
