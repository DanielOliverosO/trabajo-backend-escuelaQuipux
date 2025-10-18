package com.example.trabajo_backend_Daniel_Oliveros.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "materias")
public class Materia {

    @Id
    @Column(name = "codigo_materia", length = 20, nullable = false)
    private String codigo_materia;

    @Column(name = "materia", length = 100, nullable = false)
    private String materia;

    @Column(name = "grado", length = 5)
    private String grado;

    @Column(name = "grupo", length = 5)
    private String grupo;

    @Column(name = "profesor", length = 100)
    private String profesor;
}
