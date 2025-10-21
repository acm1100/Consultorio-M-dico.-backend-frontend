package com.health.controller;

import com.health.model.Category;
import com.health.service.ICategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de categorías (ej. especialidades médicas, tipos de servicio).
 * Proporciona endpoints CRUD (Crear, Leer, Actualizar, Borrar) para la entidad Category.
 */

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CategoryController {
    
    // Inyección de dependencia del servicio que maneja la lógica de negocio para Category.
    private final ICategoryService service;

    /**
     * Maneja la solicitud GET para obtener todas las categorías.
     * Mapea a: GET /categories
     * @return Una lista de todas las entidades Category.
     * @throws Exception Si ocurre un error durante la recuperación de datos.
     */
    @GetMapping
    public List<Category> findAll() throws Exception {
        return service.findAll();
    }

    /**
     * Maneja la solicitud GET para obtener una categoría específica por su ID.
     * Mapea a: GET /categories/{id}
     * @param id El identificador único de la categoría. Se obtiene de la URL (PathVariable).
     * @return La entidad Category correspondiente al ID.
     * @throws Exception Si la categoría no es encontrada o si ocurre otro error.
     */
    @GetMapping("/{id}")
    public Category findById(@PathVariable("id") Integer id) throws Exception {
        return service.findById(id);
    }

    /**
     * Maneja la solicitud POST para crear una nueva categoría.
     * Mapea a: POST /categories
     * @param category La entidad Category a guardar, recibida en el cuerpo de la solicitud (RequestBody).
     * Se aplica validación (@Valid) a esta entidad.
     * @return La entidad Category guardada, incluyendo el ID generado.
     * @throws Exception Si ocurre un error al guardar o la validación falla.
     */
    @PostMapping
    public Category save(@Valid @RequestBody Category category) throws Exception {
        return service.save(category);
    }

    /**
     * Maneja la solicitud PUT para actualizar una categoría existente.
     * Mapea a: PUT /categories/{id}
     * @param id El identificador único de la categoría a actualizar.
     * @param category Los nuevos datos de la categoría, recibidos en el cuerpo de la solicitud.
     * @return La entidad Category actualizada.
     * @throws Exception Si la categoría a actualizar no existe.
     */
    @PutMapping("/{id}")
    public Category update(@PathVariable("id") Integer id, @Valid @RequestBody Category category) throws Exception {
        return service.update(category, id);
    }

    /**
     * Maneja la solicitud DELETE para eliminar una categoría por su ID.
     * Mapea a: DELETE /categories/{id}
     * @param id El identificador único de la categoría a eliminar.
     * @throws Exception Si ocurre un error al intentar eliminar.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
    }
}