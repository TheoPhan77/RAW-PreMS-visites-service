package com.projetsante.visites.entities;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "type_mesure")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TypeMesure {

    @Id
    @Column(name = "code", length = 80)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "categorie", length = 80)
    private String categorie; // vital, urine, etc.

    @Column(name = "unite_defaut", length = 30)
    private String uniteDefaut;

    @Column(name = "valeur_min")
    private BigDecimal valeurMin;

    @Column(name = "valeur_max")
    private BigDecimal valeurMax;

    @Column(name = "type_valeur", length = 20)
    private String typeValeur; // num, texte, etc.
}
