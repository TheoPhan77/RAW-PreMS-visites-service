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

    // ── Auteur de la visite ───────────────────────────────────────────────────
    @Column(name = "cree_par_id", length = 30)
    private String creeParId;

    @Column(name = "cree_par_nom", length = 100)
    private String creeParNom;

    // ── Examen clinique (par visite) ──────────────────────────────────────────
    @Column(name = "saignements", length = 30)
    private String saignements;

    @Column(name = "fievre")
    private Boolean fievre;

    @Column(name = "febricite_mesure")
    private java.math.BigDecimal febriciteMesure;

    @Column(name = "ecoulement_liquide", length = 20)
    private String ecoulementLiquide;

    @Column(name = "depigmentation_peau")
    private Boolean depigmentationPeau;

    @Column(name = "hta_systolique")
    private Integer htaSystolique;

    @Column(name = "hta_diastolique")
    private Integer htaDiastolique;

    @Column(name = "perimetre_brachial")
    private java.math.BigDecimal perimetreBrachial;

    @Column(name = "hauteur_uterine")
    private java.math.BigDecimal hauteurUterine;

    @Column(name = "position_foetus", length = 30)
    private String positionFoetus;

    @Column(name = "drepanocytose")
    private Boolean drepanocytose;

    @Column(name = "diabete_preexistant")
    private Boolean diabetePreexistant;

    @Column(name = "diabete_preexistant_glycemie", length = 50)
    private String diabetePreexistantGlycemie;

    @Column(name = "diabete_gestationnel")
    private Boolean diabeteGestationnel;

    @Column(name = "diabete_gestationnel_desc", length = 200)
    private String diabeteGestionnelDesc;

    @OneToMany(mappedBy = "visite", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("visite")
    private List<Mesure> mesures;
}
