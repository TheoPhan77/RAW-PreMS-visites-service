package com.projetsante.visites.entities;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
@Entity
@Table(name = "mesure")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Mesure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mesure")
    private Long id;
    @ManyToOne
    @JoinColumn(name = "id_type_mesure", nullable = false)
    @JsonIgnore
    private TypeMesure typeMesure;
    @ManyToOne
    @JoinColumn(name = "id_consultation", nullable = false)
    @JsonIgnore
    private Visite visite;
    @Column(name = "date_mesure", nullable = false)
    private LocalDateTime dateMesure;
    @JsonProperty("valeurNum")
    @Column(name = "valeur_num")
    private BigDecimal valeur;
    @Column(name = "valeur_texte", length = 100)
    private String valeurTexte;

    @JsonProperty("code")
    public String getCode() {
        return typeMesure != null ? typeMesure.getCode() : null;
    }

    @JsonProperty("unite")
    public String getUnite() {
        return typeMesure != null ? typeMesure.getUnite() : null;
    }
}
