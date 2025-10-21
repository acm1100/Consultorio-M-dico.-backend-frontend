package com.health.controller;

import com.health.model.Specialty;
import com.health.service.ISpecialtyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/specialties")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SpecialtyController {
    
    private final ISpecialtyService service;

    @GetMapping
    public List<Specialty> findAll() throws Exception{
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Specialty findById(@PathVariable("id") Integer id) throws Exception{
        return service.findById(id);
    }

    @PostMapping
    public Specialty save(@Valid @RequestBody Specialty specialty) throws Exception{
        return service.save(specialty);
    }

    @PutMapping("/{id}")
    public Specialty update(@PathVariable("id") Integer id, @Valid @RequestBody Specialty specialty) throws Exception{
        return service.update(specialty, id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception{
        service.delete(id);
    }
}