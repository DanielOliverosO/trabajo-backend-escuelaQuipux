package com.example.trabajo_backend_Daniel_Oliveros.repositories;

import com.example.trabajo_backend_Daniel_Oliveros.models.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, String> {
}
