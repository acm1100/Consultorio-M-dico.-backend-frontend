package com.health.controller;

import com.health.model.Family;
import com.health.service.IFamilyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de la entidad Family (Familiares o Composición Familiar).
 * Proporciona los endpoints CRUD necesarios para manipular los datos de familiares.
 * La clase delega la lógica de negocio a la interfaz de servicio IFamilyService.
 */
@RestController
@RequestMapping("/families")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FamilyController {
    
    // Inyección de dependencia del servicio que implementa la lógica de negocio para Family.
    private final IFamilyService service;

    /**
     * Maneja la solicitud GET para obtener una lista de todas las entidades Family.
     * Mapea a: GET /families
     * @return Una lista de todas las entidades Family disponibles en el sistema.
     * @throws Exception Si ocurre un error al acceder a la capa de servicio/datos.
     */
    @GetMapping
    public List<Family> findAll() throws Exception {
        return service.findAll();
    }

    /**
     * Maneja la solicitud GET para obtener una entidad Family específica por su identificador.
     * Mapea a: GET /families/{id}
     * @param id El ID (Integer) de la entidad Family a buscar.
     * @return La entidad Family encontrada.
     * @throws Exception Si la entidad con el ID proporcionado no existe.
     */
    @GetMapping("/{id}")
    public Family findById(@PathVariable("id") Integer id) throws Exception {
        return service.findById(id);
    }

    /**
     * Maneja la solicitud POST para crear y guardar una nueva entidad Family.
     * Mapea a: POST /families
     * @param family La entidad Family a persistir, recibida en el cuerpo de la solicitud (@RequestBody).
     * Se aplican validaciones definidas en el modelo (@Valid).
     * @return La entidad Family guardada (que incluye el ID generado).
     * @throws Exception Si la validación falla o si ocurre un error al guardar.
     */
    @PostMapping
    public Family save(@Valid @RequestBody Family family) throws Exception {
        return service.save(family);
    }

    /**
     * Maneja la solicitud PUT para actualizar una entidad Family existente.
     * Mapea a: PUT /families/{id}
     * @param id El ID (Integer) de la entidad Family a actualizar.
     * @param family La entidad Family con los datos actualizados, recibida en el cuerpo de la solicitud.
     * @return La entidad Family actualizada.
     * @throws Exception Si la entidad no existe para ser actualizada o hay un error en el proceso.
     */
    @PutMapping("/{id}")
    public Family update(@PathVariable("id") Integer id, @Valid @RequestBody Family family) throws Exception {
        return service.update(family, id);
    }

    /**
     * Maneja la solicitud DELETE para eliminar una entidad Family por su ID.
     * Mapea a: DELETE /families/{id}
     * @param id El ID (Integer) de la entidad Family a eliminar.
     * @throws Exception Si ocurre un error al intentar eliminar.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
    }
}