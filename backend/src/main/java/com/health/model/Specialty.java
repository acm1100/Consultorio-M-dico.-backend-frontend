package com.health.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Clase que representa la entidad Specialty (Especialidad Médica) en la base de datos.
 * Define la estructura para almacenar las diferentes especialidades médicas
 * ofrecidas por el consultorio (ej. Pediatría, Cardiología, etc.).
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Specialty {

    /**
     * Identificador único de la especialidad. Es la clave primaria (Primary Key).
     * El valor es autogenerado por la base de datos (IDENTITY).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int idSpecialty;

    /**
     * Nombre de la especialidad. Campo obligatorio (NotBlank) con un máximo de 50 caracteres.
     * Este nombre no puede ser nulo en la base de datos (nullable = false).
     */
    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must not exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String name;

    /**
     * Descripción opcional de la especialidad. Máximo de 150 caracteres.
     */
    @Size(max = 150, message = "Description must not exceed 150 characters")
    @Column(length = 150)
    private String description;
}
