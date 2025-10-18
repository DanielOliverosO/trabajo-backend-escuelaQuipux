package com.example.trabajo_backend_Daniel_Oliveros.models;
import jakarta.persistence.*;
import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Data
@Entity
@Table(name = "estudiantes")
public class Estudiante {

     @Id
    @NotBlank(message = "El código no puede estar vacío")
    @Column(name = "codigo", nullable = false, unique = true, length = 20)
    private String codigo;

    @NotBlank(message = "El tipo de documento es obligatorio")
    @Column(name = "tipoDocumento", length = 5, nullable = false)
    private String tipoDocumento;

    @NotBlank(message = "El número de documento es obligatorio")
    @Column(name = "numeroDocumento", length = 20, nullable = false)
    private String numeroDocumento;

    @NotBlank(message = "El primer nombre es obligatorio")
    @Column(name = "primerNombre", length = 50, nullable = false)
    private String primerNombre;

    @NotBlank(message = "El primer apellido es obligatorio")
    @Column(name = "primerApellido", length = 50, nullable = false)
    private String primerApellido;

    @Column(name = "segundoApellido", length = 50)
    private String segundoApellido;

    @NotBlank(message = "El sexo es obligatorio")
    @Column(name = "sexo", length = 10, nullable = false)
    private String sexo;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Column(name = "fechaNacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Pattern(regexp = "\\d{10}", message = "El número de celular debe tener 10 dígitos")
    @Column(name = "celular", length = 15)
    private String celular;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El correo electrónico debe ser válido")
    @Column(name = "correoElectronico", unique = true, length = 100)
    private String correoElectronico;

    @Column(name = "direccionResidencia", length = 150)
    private String direccionResidencia;

    @Column(name = "ciudadResidencia", length = 50)
    private String ciudadResidencia;

    @Column(name = "grado", length = 5)
    private String grado;

    @Column(name = "grupo", length = 5)
    private String grupo;

    @NotBlank(message = "El estado del estudiante es obligatorio")
    @Column(name = "estado", length = 20)
    private String estado;

    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private java.util.List<Curso> cursos;
    
}
