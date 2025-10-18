package com.example.trabajo_backend_Daniel_Oliveros.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "cursos")
public class Curso {

    @EmbeddedId
    private CursoId id;

    @ManyToOne
    @MapsId("codigoEst")
    @JoinColumn(name = "codigo_est")
    @JsonIgnore
    private Estudiante estudiante;

    @Column(name = "grado", length = 5)
    private String grado;

    @Column(name = "grupo", length = 5)
    private String grupo;

    @Column(name = "nota_promedio", precision = 4, scale = 2)
    private BigDecimal notaPromedio;

    @Column(name = "fecha")
    private Integer fecha;

    @Column(name = "estado", length = 20)
    private String estado;
}
