package com.health.controller;

import com.health.model.Laboratory;
import com.health.service.ILaboratoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de la entidad Laboratory (Laboratorios).
 * Proporciona los endpoints CRUD para registrar y administrar los diferentes laboratorios
 * con los que el consultorio médico podría estar asociado.
 * La lógica de negocio es delegada a la interfaz de servicio ILaboratoryService.
 */
@RestController
@RequestMapping("/laboratories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class LaboratoryController {
    
    // Inyección de dependencia del servicio que implementa la lógica de negocio para Laboratory.
    private final ILaboratoryService service;

    /**
     * Maneja la solicitud GET para obtener una lista de todas las entidades Laboratory.
     * Mapea a: GET /laboratories
     * @return Una lista de todos los laboratorios disponibles en el sistema.
     * @throws Exception Si ocurre un error al acceder a la capa de datos.
     */
    @GetMapping
    public List<Laboratory> findAll() throws Exception {
        return service.findAll();
    }

    /**
     * Maneja la solicitud GET para obtener una entidad Laboratory específica por su identificador.
     * Mapea a: GET /laboratories/{id}
     * @param id El ID (Integer) del laboratorio a buscar.
     * @return La entidad Laboratory encontrada.
     * @throws Exception Si el laboratorio con el ID proporcionado no existe.
     */
    @GetMapping("/{id}")
    public Laboratory findById(@PathVariable("id") Integer id) throws Exception {
        return service.findById(id);
    }

    /**
     * Maneja la solicitud POST para crear y guardar una nueva entidad Laboratory.
     * Mapea a: POST /laboratories
     * @param laboratory La entidad Laboratory a persistir, recibida en el cuerpo de la solicitud (@RequestBody).
     * Se aplican validaciones definidas en el modelo (@Valid).
     * @return La entidad Laboratory guardada (que incluye el ID generado).
     * @throws Exception Si la validación falla o si ocurre un error al guardar.
     */
    @PostMapping
    public Laboratory save(@Valid @RequestBody Laboratory laboratory) throws Exception {
        return service.save(laboratory);
    }

    /**
     * Maneja la solicitud PUT para actualizar una entidad Laboratory existente.
     * Mapea a: PUT /laboratories/{id}
     * @param id El ID (Integer) del laboratorio a actualizar.
     * @param laboratory La entidad Laboratory con los datos actualizados, recibida en el cuerpo de la solicitud.
     * @return La entidad Laboratory actualizada.
     * @throws Exception Si la entidad no existe para ser actualizada o hay un error en el proceso.
     */
    @PutMapping("/{id}")
    public Laboratory update(@PathVariable("id") Integer id, @Valid @RequestBody Laboratory laboratory) throws Exception {
        return service.update(laboratory, id);
    }

    /**
     * Maneja la solicitud DELETE para eliminar una entidad Laboratory por su ID.
     * Mapea a: DELETE /laboratories/{id}
     * @param id El ID (Integer) del laboratorio a eliminar.
     * @throws Exception Si ocurre un error al intentar eliminar.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
    }
}