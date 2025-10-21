package com.health.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Clase que representa la entidad Familia (Family) en la base de datos.
 * Esta entidad probablemente se utiliza para clasificar o agrupar productos,
 * servicios o la composición familiar de un paciente, dependiendo del contexto
 * del sistema de consultorio médico.
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Family {
    
    /**
     * Identificador único de la familia. Es la clave primaria (Primary Key).
     * El valor es autogenerado por la base de datos (IDENTITY).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int idFamily;

    /**
     * Nombre de la familia/grupo. Campo obligatorio (NotBlank) con un máximo de 50 caracteres.
     * Este nombre no puede ser nulo en la base de datos (nullable = false).
     */
    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must not exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String name;

    /**
     * Descripción opcional de la familia/grupo. Máximo de 150 caracteres.
     */
    @Size(max = 150, message = "Description must not exceed 150 characters")
    @Column(length = 150)
    private String description;
}