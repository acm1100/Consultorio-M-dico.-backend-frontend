package com.health.controller;

import com.health.model.Exam;
import com.health.service.IExamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de exámenes médicos.
 * Proporciona endpoints CRUD para la entidad Exam (ej. 'Examen de Sangre', 'Radiografía', etc.).
 * Esta clase maneja las peticiones HTTP y delega la lógica de negocio al servicio (IExamService).
 */
@RestController
@RequestMapping("/exams")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ExamController {
    
    // Inyección de dependencia del servicio que contiene la lógica de negocio para los Exámenes.
    private final IExamService service;

    /**
     * Maneja la solicitud GET para obtener todos los exámenes médicos registrados.
     * Mapea a: GET /exams
     * @return Una lista de todas las entidades Exam.
     * @throws Exception Si ocurre un error al acceder a los datos.
     */
    @GetMapping
    public List<Exam> findAll() throws Exception{
        return service.findAll();
    }

    /**
     * Maneja la solicitud GET para obtener un examen específico por su ID.
     * Mapea a: GET /exams/{id}
     * @param id El identificador único del examen. Se obtiene de la URL (PathVariable).
     * @return La entidad Exam correspondiente al ID.
     * @throws Exception Si el examen con el ID proporcionado no es encontrado.
     */
    @GetMapping("/{id}")
    public Exam findById(@PathVariable("id") Integer id) throws Exception{
        return service.findById(id);
    }

    /**
     * Maneja la solicitud POST para crear un nuevo examen.
     * Mapea a: POST /exams
     * @param exam La entidad Exam a guardar, recibida en el cuerpo de la solicitud (RequestBody).
     * El objeto es validado antes de ser procesado (@Valid).
     * @return La entidad Exam guardada, incluyendo su ID generado.
     * @throws Exception Si ocurre un error al guardar o la validación falla.
     */
    @PostMapping
    public Exam save(@Valid @RequestBody Exam exam) throws Exception{
        return service.save(exam);
    }

    /**
     * Maneja la solicitud PUT para actualizar un examen existente.
     * Mapea a: PUT /exams/{id}
     * @param id El identificador único del examen a actualizar.
     * @param exam Los nuevos datos de la entidad Exam, recibidos en el cuerpo de la solicitud.
     * @return La entidad Exam actualizada.
     * @throws Exception Si el examen a actualizar no existe o si ocurre un error en el servicio.
     */
    @PutMapping("/{id}")
    public Exam update(@PathVariable("id") Integer id, @Valid @RequestBody Exam exam) throws Exception{
        return service.update(exam, id);
    }

    /**
     * Maneja la solicitud DELETE para eliminar un examen por su ID.
     * Mapea a: DELETE /exams/{id}
     * @param id El identificador único del examen a eliminar.
     * @throws Exception Si ocurre un error al intentar eliminar la entidad.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception{
        service.delete(id);
    }
}