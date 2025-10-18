package com.example.trabajo_backend_Daniel_Oliveros.models;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "evaluaciones")
public class Evaluacion {

    @Id
    @Column(name = "codigo_eval", length = 40, nullable = false)
    private String codigoEval;

    @Column(name = "codigo_estudiante", length = 20, nullable = false)
    private String codigoEstudiante;

    @Column(name = "codigo_materia", length = 20, nullable = false)
    private String codigoMateria;

    @Column(name = "fecha", nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;

    @Column(name = "grado", length = 5)
    private String grado;

    @Column(name = "profesor", length = 100)
    private String profesor;
}
