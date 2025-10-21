package com.health.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Clase que representa la entidad Laboratory (Laboratorio) en la base de datos.
 * Define la estructura para almacenar la información de los laboratorios externos
 * con los que el consultorio médico puede interactuar (para análisis de exámenes, etc.).
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Laboratory {
    
    /**
     * Identificador único del laboratorio. Es la clave primaria (Primary Key).
     * El valor es autogenerado por la base de datos (IDENTITY).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int idLaboratory;

    /**
     * Nombre del laboratorio. Campo obligatorio (NotBlank) con un máximo de 50 caracteres.
     * Este nombre no puede ser nulo en la base de datos.
     */
    @NotBlank(message = "Name is required")
    @Size(max = 50, message = "Name must not exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String name;

    /**
     * Dirección física del laboratorio. Máximo de 150 caracteres.
     */
    @Size(max = 150, message = "Address must not exceed 150 characters")
    @Column(length = 150)
    private String address;

    /**
     * Correo electrónico de contacto del laboratorio. Campo obligatorio (NotBlank),
     * debe tener formato de email válido (@Email) y un máximo de 60 caracteres.
     * No puede ser nulo en la base de datos.
     */
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Size(max = 60, message = "Email must not exceed 60 characters")
    @Column(nullable = false, length = 60)
    private String email;

    /**
     * Número de teléfono de contacto del laboratorio. Campo obligatorio (NotBlank)
     * con un máximo de 15 caracteres. No puede ser nulo en la base de datos.
     */
    @NotBlank(message = "Phone is required")
    @Size(max = 15, message = "Phone must not exceed 15 characters")
    @Column(nullable = false, length = 15)
    private String phone;
}