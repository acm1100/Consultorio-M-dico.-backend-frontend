package com.health.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int idProduct;

    @NotNull(message = "Category is required")
    @ManyToOne
    @JoinColumn(name = "id_category", nullable = false, 
               foreignKey = @ForeignKey(name = "FK_PRODUCT_CATEGORY"))
    private Category category;

    @NotNull(message = "Family is required")
    @ManyToOne
    @JoinColumn(name = "id_family", nullable = false, 
               foreignKey = @ForeignKey(name = "FK_PRODUCT_FAMILY"))
    private Family family;

    @NotNull(message = "Laboratory is required")
    @ManyToOne
    @JoinColumn(name = "id_laboratory", nullable = false, 
               foreignKey = @ForeignKey(name = "FK_PRODUCT_LABORATORY"))
    private Laboratory laboratory;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    @Column(nullable = false, length = 100)
    private String name;

    @Size(max = 250, message = "Description must not exceed 250 characters")
    @Column(length = 250)
    private String description;

    @NotNull(message = "Expired status is required")
    @Column(nullable = false)
    private boolean expired;

    @Size(max = 50, message = "Presentation must not exceed 50 characters")
    @Column(length = 50)
    private String presentation;

    @Min(value = 0, message = "Stock cannot be negative")
    @Column
    private int stock;

    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Unit price must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "Unit price must have at most 8 integer digits and 2 decimal places")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;
}