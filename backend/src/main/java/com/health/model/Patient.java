package com.health.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Clase que representa la entidad Patient (Paciente) en la base de datos.
 * Almacena los datos personales y de contacto del paciente, incluyendo validaciones
 * específicas para el DNI y el correo electrónico.
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
//@Table(name="tbl_patient", schema =  "Sistematicos")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Patient {

    /**
     * Identificador único del paciente. Es la clave primaria (Primary Key).
     * El valor es autogenerado por la base de datos (IDENTITY).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int idPatient;

    /**
     * Nombre(s) del paciente. Campo obligatorio (NotBlank) con un máximo de 70 caracteres.
     * No puede ser nulo en la base de datos.
     */
    @NotBlank(message = "First name is required")
    @Size(max = 70, message = "First name must not exceed 70 characters")
    @Column(nullable = false, length = 70)//, name="nombres")
    private String firstName;

    /**
     * Apellido(s) del paciente. Campo obligatorio (NotBlank) con un máximo de 70 caracteres.
     * No puede ser nulo en la base de datos.
     */
    @NotBlank(message = "Last name is required")
    @Size(max = 70, message = "Last name must not exceed 70 characters")
    @Column(nullable = false, length = 70)
    private String lastName;

    /**
     * DNI (Documento Nacional de Identidad). Campo obligatorio (NotBlank),
     * debe tener exactamente 8 caracteres (Size min=8, max=8).
     * Es un campo clave para la identificación del paciente.
     */
    @NotBlank(message = "DNI is required")
    @Size(min = 8, max = 8, message = "DNI must be exactly 8 characters")
    @Column(nullable = false, length = 8)
    private String dni;

    /**
     * Dirección física del paciente. Máximo de 150 caracteres. Este campo es opcional.
     */
    @Size(max = 150, message = "Address must not exceed 150 characters")
    @Column(length = 150)
    private String address;

    /**
     * Número de teléfono de contacto. Campo obligatorio (NotBlank) con un máximo de 9 caracteres.
     * No puede ser nulo en la base de datos.
     */
    @NotBlank(message = "Phone is required")
    @Size(max = 9, message = "Phone must not exceed 9 characters")
    @Column(nullable = false, length = 9)
    private String phone;

    /**
     * Correo electrónico de contacto. Campo obligatorio (NotBlank),
     * debe tener formato de email válido (@Email) y un máximo de 60 caracteres.
     * No puede ser nulo en la base de datos.
     */
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Size(max = 60, message = "Email must not exceed 60 characters")
    @Column(nullable = false, length = 60)
    private String email;

    /*public Patient() {
    }*/

    /*public Patient(int idPatient, String firstName, String lastName) {
        this.idPatient = idPatient;
        this.firstName = firstName;
        this.lastName = lastName;
    }*/
/*
    public int getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(int idPatient) {
        this.idPatient = idPatient;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    */
}
