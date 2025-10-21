package com.health.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Clase que representa la entidad Exam (Examen Médico) en la base de datos.
 * Esta entidad se utiliza para definir y almacenar los diferentes tipos de exámenes
 * o procedimientos médicos (ej. 'Examen de Sangre', 'Rayos X', etc.).
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Exam {
    
    /**
     * Identificador único del examen. Es la clave primaria (Primary Key).
     * El valor es autogenerado por la base de datos (IDENTITY).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int idExam;

    /**
     * Nombre del examen. Campo obligatorio (NotBlank) con un máximo de 50 caracteres.
     * Este nombre no puede ser nulo en la base de datos (nullable = false).
     */
    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must not exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String name;

    /**
     * Descripción opcional del examen o detalles sobre el procedimiento. Máximo de 150 caracteres.
     */
    @Size(max = 150, message = "Description must not exceed 150 characters")
    @Column(length = 150)
    private String description;
}