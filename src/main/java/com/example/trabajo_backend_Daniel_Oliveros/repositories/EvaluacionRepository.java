package com.example.trabajo_backend_Daniel_Oliveros.repositories;

import com.example.trabajo_backend_Daniel_Oliveros.models.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvaluacionRepository extends JpaRepository<Evaluacion, String> {
    List<Evaluacion> findByCodigoEstudiante(String codigoEstudiante);
    List<Evaluacion> findByCodigoMateria(String codigoMateria);
}
