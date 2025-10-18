package com.example.trabajo_backend_Daniel_Oliveros.services;

import com.example.trabajo_backend_Daniel_Oliveros.models.Materia;
import com.example.trabajo_backend_Daniel_Oliveros.repositories.MateriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MateriaService {
    private final MateriaRepository materiaRepository;

    public MateriaService(MateriaRepository materiaRepository) {
        this.materiaRepository = materiaRepository;
    }

    public List<Materia> getAllMaterias() {
        return materiaRepository.findAll();
    }
}
