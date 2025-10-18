package com.example.trabajo_backend_Daniel_Oliveros.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;

@Data
@Embeddable
public class InscripcionId implements Serializable {

    @Column(name = "codigo_curso")
    private String codigoCurso;

    @Column(name = "codigo_est")
    private String codigoEst;

}
