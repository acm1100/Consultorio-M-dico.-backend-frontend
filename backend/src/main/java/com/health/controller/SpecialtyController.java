package com.health.controller;

import com.health.model.Specialty;
import com.health.service.ISpecialtyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de la entidad Specialty (Especialidades Médicas).
 * Proporciona los endpoints CRUD básicos para administrar las diferentes especialidades
 * disponibles en el consultorio (ej. Cardiología, Pediatría, etc.).
 * La lógica de negocio es delegada a la interfaz de servicio ISpecialtyService.
 */
@RestController
@RequestMapping("/specialties")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SpecialtyController {
    
    // Inyección de dependencia del servicio que implementa la lógica de negocio para Specialty.
    private final ISpecialtyService service;

    /**
     * Maneja la solicitud GET para obtener una lista de todas las especialidades registradas.
     * Mapea a: GET /specialties
     * @return Una lista de todas las entidades Specialty disponibles.
     * @throws Exception Si ocurre un error al acceder a la capa de datos.
     */
    @GetMapping
    public List<Specialty> findAll() throws Exception{
        return service.findAll();
    }

    /**
     * Maneja la solicitud GET para obtener una especialidad específica por su identificador.
     * Mapea a: GET /specialties/{id}
     * @param id El ID (Integer) de la especialidad a buscar. Se obtiene de la URL (PathVariable).
     * @return La entidad Specialty encontrada.
     * @throws Exception Si la especialidad con el ID proporcionado no existe.
     */
    @GetMapping("/{id}")
    public Specialty findById(@PathVariable("id") Integer id) throws Exception{
        return service.findById(id);
    }

    /**
     * Maneja la solicitud POST para crear y guardar una nueva especialidad.
     * Mapea a: POST /specialties
     * @param specialty La entidad Specialty a persistir, recibida en el cuerpo de la solicitud (@RequestBody).
     * Se aplican validaciones definidas en el modelo (@Valid).
     * @return La entidad Specialty guardada (que incluye el ID generado).
     * @throws Exception Si la validación falla o si ocurre un error al guardar.
     */
    @PostMapping
    public Specialty save(@Valid @RequestBody Specialty specialty) throws Exception{
        return service.save(specialty);
    }

    /**
     * Maneja la solicitud PUT para actualizar una especialidad existente.
     * Mapea a: PUT /specialties/{id}
     * @param id El ID (Integer) de la especialidad a actualizar.
     * @param specialty La entidad Specialty con los datos actualizados, recibida en el cuerpo de la solicitud.
     * @return La entidad Specialty actualizada.
     * @throws Exception Si la entidad no existe para ser actualizada o hay un error en el proceso.
     */
    @PutMapping("/{id}")
    public Specialty update(@PathVariable("id") Integer id, @Valid @RequestBody Specialty specialty) throws Exception{
        return service.update(specialty, id);
    }

    /**
     * Maneja la solicitud DELETE para eliminar una especialidad por su ID.
     * Mapea a: DELETE /specialties/{id}
     * @param id El ID (Integer) de la especialidad a eliminar.
     * @throws Exception Si ocurre un error al intentar eliminar.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception{
        service.delete(id);
    }
}