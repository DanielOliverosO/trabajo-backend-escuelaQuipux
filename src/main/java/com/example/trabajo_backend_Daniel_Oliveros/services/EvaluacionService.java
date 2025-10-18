package com.example.trabajo_backend_Daniel_Oliveros.services;

import com.example.trabajo_backend_Daniel_Oliveros.models.Evaluacion;
import com.example.trabajo_backend_Daniel_Oliveros.repositories.EvaluacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EvaluacionService {
    private final EvaluacionRepository evaluacionRepository;

    public EvaluacionService(EvaluacionRepository evaluacionRepository) {
        this.evaluacionRepository = evaluacionRepository;
    }

    public List<Evaluacion> getAllEvaluaciones() {
        return evaluacionRepository.findAll();
    }

    public List<Evaluacion> filterEvaluaciones(Map<String, String> params) {
        List<Evaluacion> all = evaluacionRepository.findAll();
        if (params == null || params.isEmpty()) return all;

        return all.stream().filter(ev -> {
            boolean ok = true;
            if (params.containsKey("codigo_estudiante") && params.get("codigo_estudiante") != null && !params.get("codigo_estudiante").isEmpty()) {
                ok = ok && params.get("codigo_estudiante").equals(ev.getCodigoEstudiante());
            }
            if (params.containsKey("codigo_materia") && params.get("codigo_materia") != null && !params.get("codigo_materia").isEmpty()) {
                ok = ok && params.get("codigo_materia").equals(ev.getCodigoMateria());
            }
            if (params.containsKey("grado") && params.get("grado") != null && !params.get("grado").isEmpty()) {
                ok = ok && params.get("grado").equals(ev.getGrado());
            }
            if (params.containsKey("profesor") && params.get("profesor") != null && !params.get("profesor").isEmpty()) {
                ok = ok && params.get("profesor").equals(ev.getProfesor());
            }
            return ok;
        }).collect(Collectors.toList());
    }
}
