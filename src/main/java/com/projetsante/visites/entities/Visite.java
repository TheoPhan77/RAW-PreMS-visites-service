package com.projetsante.visites.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "visite")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Visite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_visite")
    private Long id;

    // Référence vers la grossesse dans patient-service
    @Column(name = "id_grossesse", nullable = false)
    private Long grossesseId;

    // Référence vers la structure dans le system
    @Column(name = "id_structure", nullable = false)
    private Long structureId;

    // Référence vers le professionnel dans authentication-service
    @Column(name = "id_professionnel", nullable = false)
    private Long professionnelId;

    @Column(name = "date_visite", nullable = false)
    private Instant dateVisite;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @OneToMany(mappedBy = "visite", cascade = CascadeType.ALL)
    private List<Mesure> mesures;

    @PrePersist
    public void prePersist() {
        if (dateVisite == null) dateVisite = Instant.now();
    }
}
