package com.projetsante.visites.dao.repositories;

import com.projetsante.visites.entities.Visite;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VisiteRepository extends JpaRepository<Visite, Long> {
    List<Visite> findByGrossesseIdOrderByDateVisiteDesc(Long grossesseId);
}
