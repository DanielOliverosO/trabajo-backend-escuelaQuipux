package com.example.trabajo_backend_Daniel_Oliveros.models;

import lombok.Data;

import java.util.List;

@Data
public class EstudianteRequest {
    private Estudiante estudiante;
    private List<Curso> cursos;
}
