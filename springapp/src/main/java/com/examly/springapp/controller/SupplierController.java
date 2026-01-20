package com.examly.springapp.controller;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8081")
@RequestMapping("/api/suppliers")
public class SupplierController {
    @Autowired
    private SupplierService service;

    @PostMapping
    public Supplier create(@RequestBody Supplier s) {
        return service.add(s);
    }

    @GetMapping
    public List<Supplier> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Supplier get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Supplier update(@PathVariable Long id, @RequestBody Supplier s) {
        return service.update(id, s);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return service.delete(id);
    }
}
