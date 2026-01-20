package com.examly.springapp.controller;

import com.examly.springapp.model.Inventory;
import com.examly.springapp.model.InventoryHistory;
import com.examly.springapp.model.Product;
import com.examly.springapp.service.InventoryService;
import com.examly.springapp.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8081")
@RequestMapping("/api/inventory")
public class InventoryController {
    @Autowired
    private InventoryService service;

    @Autowired
    private ProductService productService; 

    // Ensure an inventory row exists for productId
    @PostMapping("/ensure")
    public Inventory ensureForProduct(@RequestParam Integer productId) {
         Product product = productService.getProductById(productId);

        return service.createOrGetForProduct(product);
    }

    @GetMapping
    public List<Inventory> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Inventory get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}/min")
    public Inventory setMin(@PathVariable Long id, @RequestParam Integer minStock) {
        return service.setMinStock(id, minStock);
    }

    @PutMapping("/{id}/adjust")
    public Inventory adjust(@PathVariable Long id,
            @RequestParam Integer delta,
            @RequestParam(required = false) Long userId) {
        return service.adjust(id, delta, userId);
    }

    @GetMapping("/{id}/history")
    public List<InventoryHistory> history(@PathVariable Long id) {
        return service.history(id);
    }
}
