package com.health.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Clase que representa la entidad Product (Producto) en la base de datos.
 * Define la estructura para elementos del inventario, como medicamentos o suministros,
 * y maneja relaciones con Category, Family y Laboratory.
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Product {

    /**
     * Identificador único del producto. Es la clave primaria (Primary Key).
     * El valor es autogenerado por la base de datos (IDENTITY).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int idProduct;

    /**
     * Relación de muchos a uno con la entidad Category.
     * Define la clasificación primaria del producto. Es un campo obligatorio (NotNull).
     * Mapeado a la columna 'id_category' como clave foránea.
     */
    @NotNull(message = "Category is required")
    @ManyToOne
    @JoinColumn(name = "id_category", nullable = false, 
               foreignKey = @ForeignKey(name = "FK_PRODUCT_CATEGORY"))
    private Category category;

    /**
     * Relación de muchos a uno con la entidad Family.
     * Define la agrupación o familia del producto. Es un campo obligatorio (NotNull).
     * Mapeado a la columna 'id_family' como clave foránea.
     */
    @NotNull(message = "Family is required")
    @ManyToOne
    @JoinColumn(name = "id_family", nullable = false, 
               foreignKey = @ForeignKey(name = "FK_PRODUCT_FAMILY"))
    private Family family;

    /**
     * Relación de muchos a uno con la entidad Laboratory.
     * Define el laboratorio o fabricante asociado al producto. Es un campo obligatorio (NotNull).
     * Mapeado a la columna 'id_laboratory' como clave foránea.
     */
    @NotNull(message = "Laboratory is required")
    @ManyToOne
    @JoinColumn(name = "id_laboratory", nullable = false, 
               foreignKey = @ForeignKey(name = "FK_PRODUCT_LABORATORY"))
    private Laboratory laboratory;

    /**
     * Nombre del producto. Campo obligatorio (NotBlank) con un máximo de 100 caracteres.
     * No puede ser nulo en la base de datos.
     */
    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    @Column(nullable = false, length = 100)
    private String name;

    /**
     * Descripción del producto. Máximo de 250 caracteres. Este campo es opcional.
     */
    @Size(max = 250, message = "Description must not exceed 250 characters")
    @Column(length = 250)
    private String description;

    /**
     * Estado de caducidad del producto. Indica si el producto ha caducado (true) o no (false).
     * Campo obligatorio (NotNull).
     */
    @NotNull(message = "Expired status is required")
    @Column(nullable = false)
    private boolean expired;

    /**
     * Presentación o formato del producto (ej. "Caja de 10 tabletas"). Máximo de 50 caracteres.
     */
    @Size(max = 50, message = "Presentation must not exceed 50 characters")
    @Column(length = 50)
    private String presentation;

    /**
     * Cantidad de unidades disponibles en inventario. No puede ser un valor negativo (Min=0).
     */
    @Min(value = 0, message = "Stock cannot be negative")
    @Column
    private int stock;

    /**
     * Precio unitario del producto. Campo obligatorio (NotNull).
     * Debe ser mayor a 0 (DecimalMin) y tener una precisión máxima de 8 dígitos enteros y 2 decimales (Digits).
     * Persistido en la base de datos con precisión 10 y escala 2.
     */
    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Unit price must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "Unit price must have at most 8 integer digits and 2 decimal places")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;
}