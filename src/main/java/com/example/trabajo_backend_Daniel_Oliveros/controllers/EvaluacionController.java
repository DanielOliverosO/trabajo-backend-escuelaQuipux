package com.example.trabajo_backend_Daniel_Oliveros.controllers;

import com.example.trabajo_backend_Daniel_Oliveros.models.Evaluacion;
import com.example.trabajo_backend_Daniel_Oliveros.models.Materia;
import com.example.trabajo_backend_Daniel_Oliveros.services.EvaluacionService;
import com.example.trabajo_backend_Daniel_Oliveros.services.MateriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/evaluaciones")
@CrossOrigin(origins = "*")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;
    private final MateriaService materiaService;

    public EvaluacionController(EvaluacionService evaluacionService, MateriaService materiaService) {
        this.evaluacionService = evaluacionService;
        this.materiaService = materiaService;
    }

    @GetMapping("/getEvaluaciones")
    public List<Evaluacion> getEvaluaciones() {
        return evaluacionService.getAllEvaluaciones();
    }

    @GetMapping("/filter")
    public List<Evaluacion> filterEvaluaciones(@RequestParam Map<String, String> params) {
        return evaluacionService.filterEvaluaciones(params);
    }

    @GetMapping("/getMaterias")
    public List<Materia> getMaterias() {
        return materiaService.getAllMaterias();
    }
}
