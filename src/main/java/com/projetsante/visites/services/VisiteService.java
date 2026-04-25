package com.projetsante.visites.services;

import com.projetsante.visites.dao.repositories.MesureRepository;
import com.projetsante.visites.dao.repositories.TypeMesureRepository;
import com.projetsante.visites.dao.repositories.VisiteRepository;
import com.projetsante.visites.entities.Mesure;
import com.projetsante.visites.entities.TypeMesure;
import com.projetsante.visites.entities.Visite;
import com.projetsante.visites.resources.CreateMesureResource;
import com.projetsante.visites.resources.CreateVisiteResource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class VisiteService {

    private final VisiteRepository visiteRepository;
    private final MesureRepository mesureRepository;
    private final TypeMesureRepository typeMesureRepository;

    public List<Visite> getVisitesGrossesse(Long grossesseId) {
        return visiteRepository.findByGrossesseIdOrderByDateVisiteDesc(grossesseId);
    }

    public Visite getVisite(Long id) {
        return visiteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visite introuvable"));
    }

    public Visite creerVisite(CreateVisiteResource resource, Long professionnelId) {
        log.info("Nouvelle visite pour la grossesse {}", resource.getGrossesseId());

        // Créer la visite
        Visite visite = new Visite();
        visite.setGrossesseId(resource.getGrossesseId());
        visite.setProfessionnelId(professionnelId);
        visite.setNotes(resource.getNotes());
        visite = visiteRepository.save(visite);

        // Enregistrer les mesures associées
        if (resource.getMesures() != null) {
            for (CreateMesureResource m : resource.getMesures()) {
                // Récupérer ou créer le type de mesure
                TypeMesure typeMesure = typeMesureRepository.findById(m.getCode())
                        .orElse(null);

                Mesure mesure = new Mesure();
                mesure.setVisite(visite);
                mesure.setTypeMesure(typeMesure);
                mesure.setValeurNum(m.getValeurNum());
                mesure.setValeurTexte(m.getValeurTexte());
                mesure.setUnite(m.getUnite());
                mesureRepository.save(mesure);
            }
        }

        return visite;
    }

    public Visite modifierVisite(Long id, CreateVisiteResource resource, Long professionnelId) {
        Visite visite = getVisite(id);

        if (!visite.getProfessionnelId().equals(professionnelId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à modifier cette visite");
        }

        visite.setNotes(resource.getNotes());
        return visiteRepository.save(visite);
    }
}
