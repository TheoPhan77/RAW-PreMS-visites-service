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
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
@Service
@Slf4j
@RequiredArgsConstructor
public class VisiteService {
    private final VisiteRepository visiteRepository;
    private final MesureRepository mesureRepository;
    private final TypeMesureRepository typeMesureRepository;

    public List<Visite> listerVisites() {
        return visiteRepository.findAll();
    }

    public Visite getVisite(Long id) {
        return visiteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visite introuvable : " + id));
    }

    public List<Visite> getVisitesByGrossesse(Long grossesseId) {
        return visiteRepository.findByGrossesseId(grossesseId);
    }

    public List<Visite> getVisitesByPatiente(String patienteId) {
        return visiteRepository.findByPatienteId(patienteId);
    }

    @Transactional
    public Visite creerVisite(CreateVisiteResource resource) {
        Visite visite = new Visite();
        visite.setGrossesseId(resource.getGrossesseId());
        visite.setPatienteId(resource.getPatienteId());          // id_personne_concernee (V5)
        visite.setProfessionnelId(resource.getProfessionnelId());
        visite.setTypeConsultationId(1L);                        // Consultation prénatale (V13 seed)
        visite.setStatutConsultationId(1L);                      // PROGRAMMEE (V13 seed)
        visite.setStatut("PROGRAMMEE");                          // Dénormalisé pour affichage frontend
        visite.setDateHeureDebut(LocalDateTime.now());
        visite.setResumeConsultation(resource.getNotes());
        return visiteRepository.save(visite);
    }

    @Transactional
    public Visite modifierVisite(Long id, CreateVisiteResource resource) {
        Visite visite = getVisite(id);
        visite.setResumeConsultation(resource.getNotes());
        return visiteRepository.save(visite);
    }

    @Transactional
    public Mesure ajouterMesure(Long visiteId, CreateMesureResource resource) {
        Visite visite = getVisite(visiteId);
        TypeMesure type = typeMesureRepository.findByCode(resource.getCode())
                .orElseThrow(() -> new RuntimeException("Type de mesure introuvable : " + resource.getCode()));
        Mesure mesure = new Mesure();
        mesure.setVisite(visite);
        mesure.setTypeMesure(type);
        mesure.setValeur(resource.getValeurNum());
        mesure.setValeurTexte(resource.getValeurTexte());
        mesure.setDateMesure(LocalDateTime.now());
        return mesureRepository.save(mesure);
    }

    public List<TypeMesure> listerTypesMesure() {
        return typeMesureRepository.findAll();
    }
}
