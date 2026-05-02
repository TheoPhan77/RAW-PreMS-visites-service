package com.projetsante.visites.controllers;

import com.projetsante.visites.entities.Mesure;
import com.projetsante.visites.entities.Visite;
import com.projetsante.visites.resources.CreateMesureResource;
import com.projetsante.visites.resources.CreateVisiteResource;
import com.projetsante.visites.services.VisiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/visites")
@RequiredArgsConstructor
public class VisiteController {

    private final VisiteService visiteService;

    @GetMapping
    public List<Visite> getAllVisites() {
        return visiteService.listerVisites();
    }

    @GetMapping("/grossesse/{grossesseId}")
    public List<Visite> getVisitesGrossesse(@PathVariable Long grossesseId) {
        return visiteService.getVisitesByGrossesse(grossesseId);
    }

    @GetMapping("/patiente/{patienteId}")
    public List<Visite> getVisitesPatiente(@PathVariable String patienteId) {
        return visiteService.getVisitesByPatiente(patienteId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Visite> getVisite(@PathVariable Long id) {
        return ResponseEntity.ok(visiteService.getVisite(id));
    }

    @PostMapping
    public ResponseEntity<Visite> creerVisite(
            @RequestBody CreateVisiteResource resource,
            @RequestHeader(value = "X-Professionnel-Id", required = false) String professionnelId) {
        resource.setProfessionnelId(professionnelId);
        return ResponseEntity.ok(visiteService.creerVisite(resource));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Visite> modifierVisite(
            @PathVariable Long id,
            @RequestBody CreateVisiteResource resource) {
        return ResponseEntity.ok(visiteService.modifierVisite(id, resource));
    }

    @PostMapping("/{id}/mesures")
    public ResponseEntity<Mesure> ajouterMesure(
            @PathVariable Long id,
            @RequestBody CreateMesureResource resource) {
        return ResponseEntity.ok(visiteService.ajouterMesure(id, resource));
    }
}
