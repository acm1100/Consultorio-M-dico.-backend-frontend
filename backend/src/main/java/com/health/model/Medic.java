package com.health.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Clase que representa la entidad Medic (Médico) en la base de datos.
 * Almacena la información de cada doctor, incluyendo su nombre, registro profesional (CMP)
 * y la especialidad a la que pertenece, mediante una relación de clave foránea.
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Medic {
    
    /**
     * Identificador único del médico. Es la clave primaria (Primary Key).
     * El valor es autogenerado por la base de datos (IDENTITY).
     */
    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMedic;

    /**
     * Relación de muchos a uno con la entidad Specialty.
     * Define la especialidad a la que pertenece el médico. Es un campo obligatorio (NotNull).
     * Mapeado a la columna 'id_specialty' como clave foránea.
     */
    @NotNull(message = "Specialty is required")
    @ManyToOne
    @JoinColumn(name ="id_specialty", nullable = false,
                 foreignKey = @ForeignKey( name="FK_MEDIC_SPECIALTY"))
    private Specialty specialty;

    /**
     * Nombre del médico. Campo obligatorio (NotBlank) con un máximo de 70 caracteres.
     */
    @NotBlank(message = "First name is required")
    @Size(max = 70, message = "First name must not exceed 70 characters")
    @Column(nullable = false, length = 70)
    private String firstName;

    /**
     * Apellido del médico. Campo obligatorio (NotBlank) con un máximo de 70 caracteres.
     */
    @NotBlank(message = "Last name is required")
    @Size(max = 70, message = "Last name must not exceed 70 characters")
    @Column(nullable = false, length = 70)
    private String lastName;

    /**
     * CMP (Código Médico Profesional) o Registro Médico. Campo obligatorio (NotBlank)
     * con un máximo de 12 caracteres. Identificador único y profesional del médico.
     */
    @NotBlank(message = "CMP is required")
    @Size(max = 12, message = "CMP must not exceed 12 characters")
    @Column(nullable = false, length = 12)
    private String cmp;

    /**
     * URL de la foto de perfil del médico. Máximo de 250 caracteres.
     * Este campo es opcional.
     */
    @Size(max = 250, message = "Photo URL must not exceed 250 characters")
    @Column(length = 250)
    private String photoUrl;
}