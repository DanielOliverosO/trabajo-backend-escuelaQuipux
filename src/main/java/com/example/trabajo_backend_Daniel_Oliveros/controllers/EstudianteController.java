package com.example.trabajo_backend_Daniel_Oliveros.controllers;

import com.example.trabajo_backend_Daniel_Oliveros.models.Estudiante;
import com.example.trabajo_backend_Daniel_Oliveros.models.EstudianteRequest;
import com.example.trabajo_backend_Daniel_Oliveros.services.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
@CrossOrigin(origins = "http://localhost:4200")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping("/getEstudiante")
    public List<Estudiante> getAllEstudiantes() {
        return estudianteService.getAllEstudiantes();
    }

    @GetMapping("/nextCodigo")
    public String getNextCodigo() {
        return estudianteService.getNextCodigo();
    }

    @PostMapping("/postEstudiante")
    public Estudiante createEstudiante(@RequestBody EstudianteRequest request) {
        return estudianteService.createEstudiante(request);
    }
}