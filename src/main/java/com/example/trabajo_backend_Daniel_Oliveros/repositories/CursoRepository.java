package com.example.trabajo_backend_Daniel_Oliveros.repositories;

import com.example.trabajo_backend_Daniel_Oliveros.models.Curso;
import com.example.trabajo_backend_Daniel_Oliveros.models.CursoId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, CursoId> {
}
