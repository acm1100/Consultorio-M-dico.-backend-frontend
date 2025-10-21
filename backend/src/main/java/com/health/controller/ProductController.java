package com.health.controller;

import com.health.model.Product;
import com.health.service.IProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de la entidad Product (Productos/Inventario).
 * Proporciona los endpoints CRUD y funcionalidades de búsqueda específicas
 * basadas en categorías, familias, laboratorios y estado de caducidad.
 * La lógica de negocio es delegada a la interfaz de servicio IProductService.
 */
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {
    
    // Inyección de dependencia del servicio que implementa la lógica de negocio para Product.
    private final IProductService service;

    /**
     * Maneja la solicitud GET para obtener una lista de todos los productos registrados.
     * Mapea a: GET /products
     * @return Una lista de todas las entidades Product disponibles en el inventario.
     * @throws Exception Si ocurre un error al acceder a la capa de datos.
     */
    @GetMapping
    public List<Product> findAll() throws Exception {
        return service.findAll();
    }

    /**
     * Maneja la solicitud GET para obtener un producto específico por su identificador.
     * Mapea a: GET /products/{id}
     * @param id El ID (Integer) del producto a buscar. Se obtiene de la URL (PathVariable).
     * @return La entidad Product encontrada.
     * @throws Exception Si el producto con el ID proporcionado no existe.
     */
    @GetMapping("/{id}")
    public Product findById(@PathVariable("id") Integer id) throws Exception {
        return service.findById(id);
    }

    /**
     * Maneja la solicitud POST para crear y guardar un nuevo producto.
     * Mapea a: POST /products
     * @param product La entidad Product a persistir, recibida en el cuerpo de la solicitud (@RequestBody).
     * Se aplican validaciones definidas en el modelo (@Valid).
     * @return La entidad Product guardada (que incluye el ID generado).
     * @throws Exception Si la validación falla o si ocurre un error al guardar.
     */
    @PostMapping
    public Product save(@Valid @RequestBody Product product) throws Exception {
        return service.save(product);
    }

    /**
     * Maneja la solicitud PUT para actualizar un producto existente.
     * Mapea a: PUT /products/{id}
     * @param id El ID (Integer) del producto a actualizar.
     * @param product La entidad Product con los datos actualizados, recibida en el cuerpo de la solicitud.
     * @return La entidad Product actualizada.
     * @throws Exception Si la entidad no existe para ser actualizada o hay un error en el proceso.
     */
    @PutMapping("/{id}")
    public Product update(@PathVariable("id") Integer id, @Valid @RequestBody Product product) throws Exception {
        return service.update(product, id);
    }

    /**
     * Maneja la solicitud DELETE para eliminar un producto por su ID.
     * Mapea a: DELETE /products/{id}
     * @param id El ID (Integer) del producto a eliminar.
     * @throws Exception Si ocurre un error al intentar eliminar.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
    }

    // -------------------------------------------------------------------------------------------------
    // Endpoints adicionales para búsquedas específicas
    // -------------------------------------------------------------------------------------------------

    /**
     * Maneja la solicitud GET para obtener productos filtrados por el ID de una categoría.
     * Mapea a: GET /products/category/{categoryId}
     * @param categoryId El ID (Integer) de la categoría por la que se desea filtrar.
     * @return Una lista de entidades Product que pertenecen a la categoría indicada.
     * @throws Exception Si la búsqueda falla.
     */
    @GetMapping("/category/{categoryId}")
    public List<Product> findByCategory(@PathVariable("categoryId") Integer categoryId) throws Exception {
        return service.findByCategoryId(categoryId);
    }

    /**
     * Maneja la solicitud GET para obtener productos filtrados por el ID de una familia.
     * Mapea a: GET /products/family/{familyId}
     * @param familyId El ID (Integer) de la familia por la que se desea filtrar.
     * @return Una lista de entidades Product que pertenecen a la familia indicada.
     * @throws Exception Si la búsqueda falla.
     */
    @GetMapping("/family/{familyId}")
    public List<Product> findByFamily(@PathVariable("familyId") Integer familyId) throws Exception {
        return service.findByFamilyId(familyId);
    }

    /**
     * Maneja la solicitud GET para obtener productos filtrados por el ID de un laboratorio.
     * Mapea a: GET /products/laboratory/{laboratoryId}
     * @param laboratoryId El ID (Integer) del laboratorio por el que se desea filtrar.
     * @return Una lista de entidades Product que pertenecen al laboratorio indicado.
     * @throws Exception Si la búsqueda falla.
     */
    @GetMapping("/laboratory/{laboratoryId}")
    public List<Product> findByLaboratory(@PathVariable("laboratoryId") Integer laboratoryId) throws Exception {
        return service.findByLaboratoryId(laboratoryId);
    }

    /**
     * Maneja la solicitud GET para obtener productos filtrados por su estado de caducidad.
     * Mapea a: GET /products/expired/{expired}
     * @param expired Valor booleano que indica si el producto está caducado (true) o no (false).
     * @return Una lista de entidades Product que cumplen con el estado de caducidad.
     * @throws Exception Si la búsqueda falla.
     */
    @GetMapping("/expired/{expired}")
    public List<Product> findByExpired(@PathVariable("expired") boolean expired) throws Exception {
        return service.findByExpired(expired);
    }
}