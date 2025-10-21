package com.health.model;

import jakarta.persistence.*;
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
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Medic {
    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMedic;

    @NotNull(message = "Specialty is required")
    @ManyToOne
    @JoinColumn(name ="id_specialty", nullable = false,
                    foreignKey = @ForeignKey( name="FK_MEDIC_SPECIALTY"))
    private Specialty specialty;

    @NotBlank(message = "First name is required")
    @Size(max = 70, message = "First name must not exceed 70 characters")
    @Column(nullable = false, length = 70)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 70, message = "Last name must not exceed 70 characters")
    @Column(nullable = false, length = 70)
    private String lastName;

    @NotBlank(message = "CMP is required")
    @Size(max = 12, message = "CMP must not exceed 12 characters")
    @Column(nullable = false, length = 12)
    private String cmp;

    @Size(max = 250, message = "Photo URL must not exceed 250 characters")
    @Column(length = 250)
    private String photoUrl;
}
