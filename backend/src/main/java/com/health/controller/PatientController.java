package com.health.controller;

import com.health.model.Patient;
import com.health.service.IPatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de la entidad Patient (Paciente).
 * Es el componente principal para administrar la información de los pacientes en el sistema.
 * Proporciona los endpoints CRUD (Crear, Leer, Actualizar, Borrar) para la entidad Patient.
 */
@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PatientController {
    
    // Inyección de dependencia del servicio que implementa la lógica de negocio para Patient.
    private final IPatientService service;

    /**
     * Maneja la solicitud GET para obtener una lista de todos los pacientes registrados.
     * Mapea a: GET /patients
     * @return Una lista de todas las entidades Patient disponibles en el sistema.
     * @throws Exception Si ocurre un error al acceder a la capa de datos.
     */
    @GetMapping
    public List<Patient> findAll() throws Exception{
        return service.findAll();
    }

    /**
     * Maneja la solicitud GET para obtener un paciente específico por su identificador.
     * Mapea a: GET /patients/{id}
     * @param id El ID (Integer) del paciente a buscar. Se obtiene de la URL (PathVariable).
     * @return La entidad Patient encontrada.
     * @throws Exception Si el paciente con el ID proporcionado no existe.
     */
    @GetMapping("/{id}")
    public Patient findById(@PathVariable("id") Integer id) throws Exception{
        return service.findById(id);
    }

    /**
     * Maneja la solicitud POST para crear y guardar un nuevo paciente.
     * Mapea a: POST /patients
     * @param patient La entidad Patient a persistir, recibida en el cuerpo de la solicitud (@RequestBody).
     * Se aplican validaciones definidas en el modelo (@Valid).
     * @return La entidad Patient guardada (que incluye el ID generado).
     * @throws Exception Si la validación falla o si ocurre un error al guardar.
     */
    @PostMapping
    public Patient save(@Valid @RequestBody Patient patient) throws Exception{
        return service.save(patient);
    }

    /**
     * Maneja la solicitud PUT para actualizar un paciente existente.
     * Mapea a: PUT /patients/{id}
     * @param id El ID (Integer) del paciente a actualizar.
     * @param patient La entidad Patient con los datos actualizados, recibida en el cuerpo de la solicitud.
     * @return La entidad Patient actualizada.
     * @throws Exception Si la entidad no existe para ser actualizada o hay un error en el proceso.
     */
    @PutMapping("/{id}")
    public Patient update(@PathVariable("id") Integer id, @Valid @RequestBody Patient patient) throws Exception{
        return service.update(patient, id);
    }

    /**
     * Maneja la solicitud DELETE para eliminar un paciente por su ID.
     * Mapea a: DELETE /patients/{id}
     * @param id El ID (Integer) del paciente a eliminar.
     * @throws Exception Si ocurre un error al intentar eliminar.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception{
        service.delete(id);
    }
}