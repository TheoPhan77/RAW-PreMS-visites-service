package com.projetsante.visites.entities;
import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import java.util.List;
@Entity
@Table(name = "consultation")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Visite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_consultation")
    private Long id;

    // Grossesse concernée (BDD V5 : id_grossesse)
    @Column(name = "id_grossesse")
    private Long grossesseId;

    // Patiente concernée (BDD V5 : id_personne_concernee)
    @Column(name = "id_personne_concernee", length = 8)
    private String patienteId;

    // Professionnel de santé (BDD V5 : id_professionnel)
    @Column(name = "id_professionnel", length = 8)
    private String professionnelId;

    // Type de consultation FK (BDD V5 : id_type_consultation)
    @Column(name = "id_type_consultation")
    private Long typeConsultationId;

    // Statut FK (BDD V5 : id_statut_consultation)
    @Column(name = "id_statut_consultation")
    private Long statutConsultationId;

    // Statut texte dénormalisé pour affichage rapide (hors V5, pratique frontend)
    @Column(name = "statut", length = 20)
    private String statut;

    // Date prévue (BDD V5 : date_consultation_prevue)
    @JsonProperty("dateVisite")
    @Column(name = "date_consultation_prevue")
    private LocalDateTime dateHeureDebut;

    // Date réalisée (BDD V5 : date_consultation_realisee)
    @Column(name = "date_consultation_realisee")
    private LocalDateTime dateHeureFin;

    @Column(name = "cree_le", updatable = false)
    private LocalDateTime creeLe;

    @Column(name = "modifie_le")
    private LocalDateTime modifieLe;

    // Titre personnalisé (optionnel — affiché à la place de "Visite #ID")
    @Column(name = "titre", length = 150)
    private String titre;

    @jakarta.persistence.PrePersist
    protected void onCreate() {
        creeLe = LocalDateTime.now();
        modifieLe = LocalDateTime.now();
    }

    @jakarta.persistence.PreUpdate
    protected void onUpdate() {
        modifieLe = LocalDateTime.now();
    }

    // Notes cliniques (BDD V5 : notes)
    @JsonProperty("notes")
    @Column(name = "notes")
    private String resumeConsultation;

    @OneToMany(mappedBy = "visite", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("visite")
    private List<Mesure> mesures;
}
