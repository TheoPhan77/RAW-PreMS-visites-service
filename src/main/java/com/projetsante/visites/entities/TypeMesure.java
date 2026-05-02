package com.projetsante.visites.entities;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity
@Table(name = "type_mesure")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class TypeMesure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_type_mesure")
    private Long id;
    @Column(name = "libelle_type_mesure", nullable = false, length = 200)
    private String nom;
    @Column(name = "code", length = 30)
    private String code;
    @Column(name = "valeur_min")
    private BigDecimal valeurMin;
    @Column(name = "valeur_max")
    private BigDecimal valeurMax;
    @Column(name = "id_unite", length = 7)
    private String unite;
}