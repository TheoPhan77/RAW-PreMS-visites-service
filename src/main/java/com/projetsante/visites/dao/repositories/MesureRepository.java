package com.projetsante.visites.dao.repositories;

import com.projetsante.visites.entities.Mesure;
import com.projetsante.visites.entities.TypeMesure;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MesureRepository extends JpaRepository<Mesure, Long> {
    List<Mesure> findByVisiteId(Long visiteId);
    List<Mesure> findByVisiteIdAndTypeMesure(Long visiteId, TypeMesure typeMesure);
}
