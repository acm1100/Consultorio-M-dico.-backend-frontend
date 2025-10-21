package com.health.controller;

import com.health.model.Medic;
import com.health.service.IMedicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de la entidad Medic (Médicos).
 * Proporciona los endpoints CRUD básicos para administrar el personal médico
 * e incluye una funcionalidad específica de búsqueda por especialidad.
 * La lógica de negocio es delegada a la interfaz de servicio IMedicService.
 */
@RestController
@RequestMapping("/medics")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MedicController {
    
    // Inyección de dependencia del servicio que implementa la lógica de negocio para Medic.
    private final IMedicService service;

    /**
     * Maneja la solicitud GET para obtener una lista de todos los médicos registrados.
     * Mapea a: GET /medics
     * @return Una lista de todas las entidades Medic disponibles en el sistema.
     * @throws Exception Si ocurre un error al acceder a la capa de datos.
     */
    @GetMapping
    public List<Medic> findAll() throws Exception{
        return service.findAll();
    }

    /**
     * Maneja la solicitud GET para obtener un médico específico por su identificador.
     * Mapea a: GET /medics/{id}
     * @param id El ID (Integer) del médico a buscar.
     * @return La entidad Medic encontrada.
     * @throws Exception Si el médico con el ID proporcionado no existe.
     */
    @GetMapping("/{id}")
    public Medic findById(@PathVariable("id") Integer id) throws Exception{
        return service.findById(id);
    }

    /**
     * Maneja la solicitud POST para crear y guardar una nueva entidad Medic.
     * Mapea a: POST /medics
     * @param medic La entidad Medic a persistir, recibida en el cuerpo de la solicitud (@RequestBody).
     * Se aplican validaciones definidas en el modelo (@Valid).
     * @return La entidad Medic guardada (que incluye el ID generado).
     * @throws Exception Si la validación falla o si ocurre un error al guardar.
     */
    @PostMapping
    public Medic save(@Valid @RequestBody Medic medic) throws Exception{
        return service.save(medic);
    }

    /**
     * Maneja la solicitud PUT para actualizar una entidad Medic existente.
     * Mapea a: PUT /medics/{id}
     * @param id El ID (Integer) del médico a actualizar.
     * @param medic La entidad Medic con los datos actualizados, recibida en el cuerpo de la solicitud.
     * @return La entidad Medic actualizada.
     * @throws Exception Si la entidad no existe para ser actualizada o hay un error en el proceso.
     */
    @PutMapping("/{id}")
    public Medic update(@PathVariable("id") Integer id, @Valid @RequestBody Medic medic) throws Exception{
        return service.update(medic, id);
    }

    /**
     * Maneja la solicitud DELETE para eliminar un médico por su ID.
     * Mapea a: DELETE /medics/{id}
     * @param id El ID (Integer) del médico a eliminar.
     * @throws Exception Si ocurre un error al intentar eliminar.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception{
        service.delete(id);
    }

    /**
     * Maneja la solicitud GET para obtener una lista de médicos filtrada por una especialidad específica.
     * Mapea a: GET /medics/specialty/{specialtyId}
     * @param specialtyId El ID (Integer) de la especialidad por la que se desea filtrar.
     * @return Una lista de entidades Medic que pertenecen a la especialidad indicada.
     * @throws Exception Si la búsqueda o el acceso a datos fallan.
     */
    @GetMapping("/specialty/{specialtyId}")
    public List<Medic> findBySpecialty(@PathVariable("specialtyId") Integer specialtyId) throws Exception{
        return service.findBySpecialtyId(specialtyId);
    }
}