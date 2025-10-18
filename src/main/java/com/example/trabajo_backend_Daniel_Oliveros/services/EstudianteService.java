package com.example.trabajo_backend_Daniel_Oliveros.services;

import com.example.trabajo_backend_Daniel_Oliveros.models.Curso;
import com.example.trabajo_backend_Daniel_Oliveros.models.CursoId;
import com.example.trabajo_backend_Daniel_Oliveros.models.Estudiante;
import com.example.trabajo_backend_Daniel_Oliveros.models.EstudianteRequest;
import com.example.trabajo_backend_Daniel_Oliveros.repositories.CursoRepository;
import com.example.trabajo_backend_Daniel_Oliveros.repositories.EstudianteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public List<Estudiante> getAllEstudiantes() {
        return estudianteRepository.findAll();
    }

    public String getNextCodigo() {
        Estudiante lastEstudiante = estudianteRepository.findTopByOrderByCodigoDesc();
        if (lastEstudiante == null) {
            return "1";
        }
        int lastCodigo = Integer.parseInt(lastEstudiante.getCodigo());
        return String.valueOf(lastCodigo + 1);
    }

    @Transactional
    public Estudiante createEstudiante(EstudianteRequest request) {
        Estudiante estudiante = request.getEstudiante();
        List<Curso> cursos = request.getCursos();

        Estudiante savedEstudiante = estudianteRepository.save(estudiante);

        if (cursos != null && !cursos.isEmpty()) {
            for (Curso curso : cursos) {
                CursoId cursoId = new CursoId();
                cursoId.setCodigoEst(savedEstudiante.getCodigo());
                cursoId.setCodigoCurso(curso.getId().getCodigoCurso());
                curso.setId(cursoId);
                curso.setEstudiante(savedEstudiante);
                cursoRepository.save(curso);
            }
        }

        return savedEstudiante;
    }
}
