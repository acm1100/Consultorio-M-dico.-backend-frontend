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

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
//@Table(name="tbl_patient", schema =  "Sistematicos")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int idPatient;

    @NotBlank(message = "First name is required")
    @Size(max = 70, message = "First name must not exceed 70 characters")
    @Column(nullable = false, length = 70)//, name="nombres")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 70, message = "Last name must not exceed 70 characters")
    @Column(nullable = false, length = 70)
    private String lastName;

    @NotBlank(message = "DNI is required")
    @Size(min = 8, max = 8, message = "DNI must be exactly 8 characters")
    @Column(nullable = false, length = 8)
    private String dni;

    @Size(max = 150, message = "Address must not exceed 150 characters")
    @Column(length = 150)
    private String address;

    @NotBlank(message = "Phone is required")
    @Size(max = 9, message = "Phone must not exceed 9 characters")
    @Column(nullable = false, length = 9)
    private String phone;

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
