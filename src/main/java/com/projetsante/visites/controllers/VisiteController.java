package com.projetsante.visites.controllers;

import com.projetsante.visites.entities.Visite;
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

    // GET /visites/grossesse/{grossesseId} → historique des visites d'une grossesse
    @GetMapping("/grossesse/{grossesseId}")
    public List<Visite> getVisitesGrossesse(@PathVariable Long grossesseId) {
        return visiteService.getVisitesGrossesse(grossesseId);
    }

    // GET /visites/{id} → détail d'une visite
    @GetMapping("/{id}")
    public ResponseEntity<Visite> getVisite(@PathVariable Long id) {
        return ResponseEntity.ok(visiteService.getVisite(id));
    }

    // POST /visites → crée une visite avec ses mesures
    // X-Professionnel-Id injecté par la Gateway depuis le token JWT
    @PostMapping
    public ResponseEntity<Visite> creerVisite(
            @RequestBody CreateVisiteResource resource,
            @RequestHeader("X-Professionnel-Id") Long professionnelId) {
        return ResponseEntity.ok(visiteService.creerVisite(resource, professionnelId));
    }

    // PUT /visites/{id} → modifie les notes d'une visite
    @PutMapping("/{id}")
    public ResponseEntity<Visite> modifierVisite(
            @PathVariable Long id,
            @RequestBody CreateVisiteResource resource,
            @RequestHeader("X-Professionnel-Id") Long professionnelId) {
        return ResponseEntity.ok(visiteService.modifierVisite(id, resource, professionnelId));
    }
}
