package com.health.controller;

import com.health.model.Laboratory;
import com.health.service.ILaboratoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/laboratories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class LaboratoryController {
    
    private final ILaboratoryService service;

    @GetMapping
    public List<Laboratory> findAll() throws Exception {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Laboratory findById(@PathVariable("id") Integer id) throws Exception {
        return service.findById(id);
    }

    @PostMapping
    public Laboratory save(@Valid @RequestBody Laboratory laboratory) throws Exception {
        return service.save(laboratory);
    }

    @PutMapping("/{id}")
    public Laboratory update(@PathVariable("id") Integer id, @Valid @RequestBody Laboratory laboratory) throws Exception {
        return service.update(laboratory, id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
    }
}