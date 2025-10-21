package com.health.controller;

import com.health.model.Product;
import com.health.service.IProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {
    
    private final IProductService service;

    @GetMapping
    public List<Product> findAll() throws Exception {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable("id") Integer id) throws Exception {
        return service.findById(id);
    }

    @PostMapping
    public Product save(@Valid @RequestBody Product product) throws Exception {
        return service.save(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable("id") Integer id, @Valid @RequestBody Product product) throws Exception {
        return service.update(product, id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
    }

    // Endpoints adicionales para búsquedas específicas
    @GetMapping("/category/{categoryId}")
    public List<Product> findByCategory(@PathVariable("categoryId") Integer categoryId) throws Exception {
        return service.findByCategoryId(categoryId);
    }

    @GetMapping("/family/{familyId}")
    public List<Product> findByFamily(@PathVariable("familyId") Integer familyId) throws Exception {
        return service.findByFamilyId(familyId);
    }

    @GetMapping("/laboratory/{laboratoryId}")
    public List<Product> findByLaboratory(@PathVariable("laboratoryId") Integer laboratoryId) throws Exception {
        return service.findByLaboratoryId(laboratoryId);
    }

    @GetMapping("/expired/{expired}")
    public List<Product> findByExpired(@PathVariable("expired") boolean expired) throws Exception {
        return service.findByExpired(expired);
    }
}