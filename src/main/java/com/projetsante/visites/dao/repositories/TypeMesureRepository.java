package com.projetsante.visites.dao.repositories;

import com.projetsante.visites.entities.TypeMesure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeMesureRepository extends JpaRepository<TypeMesure, String> {
}
