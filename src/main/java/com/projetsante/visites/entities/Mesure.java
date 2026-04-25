package com.projetsante.visites.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.math.BigDecimal;

@Entity
@Table(name = "mesure")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mesure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mesure")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_visite", nullable = false)
    @JsonIgnore
    private Visite visite;

    // Référence vers type_mesure para o código
    @ManyToOne
    @JoinColumn(name = "code", nullable = false)
    private TypeMesure typeMesure;

    // Valeur numérique si applicable (ex: 70.5 pour le poids)
    @Column(name = "valeur_num")
    private BigDecimal valeurNum;

    // Valeur texte si applicable (ex: "120/80" pour la tension)
    @Column(name = "valeur_texte")
    private String valeurTexte;

    // Unité de mesure (ex: kg, cm, bpm...)
    @Column(name = "unite")
    private String unite;

    @Column(name = "date_mesure", nullable = false)
    private Instant dateMesure;

    @PrePersist
    public void prePersist() {
        if (dateMesure == null) dateMesure = Instant.now();
    }
}
