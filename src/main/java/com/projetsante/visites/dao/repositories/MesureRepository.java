package com.projetsante.visites.dao.repositories;

import com.projetsante.visites.entities.Mesure;
import com.projetsante.visites.entities.TypeMesure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MesureRepository extends JpaRepository<Mesure, Long> {
    List<Mesure> findByVisiteId(Long visiteId);
    List<Mesure> findByVisiteIdAndTypeMesure(Long visiteId, TypeMesure typeMesure);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("DELETE FROM Mesure m WHERE m.visite.id = :visiteId")
    void deleteByVisiteId(@Param("visiteId") Long visiteId);
}
