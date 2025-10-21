package com.health.controller;

import com.health.model.Family;
import com.health.service.IFamilyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/families")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FamilyController {
    
    private final IFamilyService service;

    @GetMapping
    public List<Family> findAll() throws Exception {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Family findById(@PathVariable("id") Integer id) throws Exception {
        return service.findById(id);
    }

    @PostMapping
    public Family save(@Valid @RequestBody Family family) throws Exception {
        return service.save(family);
    }

    @PutMapping("/{id}")
    public Family update(@PathVariable("id") Integer id, @Valid @RequestBody Family family) throws Exception {
        return service.update(family, id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
    }
}