package com.examly.springapp.service;

import com.examly.springapp.model.Inventory;
import com.examly.springapp.model.InventoryHistory;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.InventoryHistoryRepo;
import com.examly.springapp.repository.InventoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {
    @Autowired
    private InventoryRepo inventoryRepo;
    @Autowired
    private InventoryHistoryRepo historyRepo;

    // public Inventory createOrGetForProduct(Integer productId) {
    // return inventoryRepo.findByProductId(productId)
    // .orElseGet(() -> inventoryRepo.save(new Inventory(productId, 0, 0)));
    // }

    public Inventory createOrGetForProduct(Product product) {
        return inventoryRepo.findByProduct(product).orElseGet(() ->
        {
            Inventory inv = new Inventory(0, 0);
            inv.setProduct(product);
            return inventoryRepo.save(inv);
        });
    }

    public List<Inventory> getAll() {
        return inventoryRepo.findAll();
    }

    public Inventory getById(Long id) {
        return inventoryRepo.findById(id).orElse(null);
    }

    public Inventory setMinStock(Long id, Integer minStock) {
        return inventoryRepo.findById(id).map(inv -> {
            inv.setMinStockLevel(minStock == null ? 0 : minStock);
            return inventoryRepo.save(inv);
        }).orElse(null);
    }

    public Inventory adjust(Long id, Integer delta, Long userId) {
        return inventoryRepo.findById(id).map(inv -> {
            int current = inv.getStockLevel() == null ? 0 : inv.getStockLevel();
            inv.setStockLevel(current + (delta == null ? 0 : delta));
            Inventory saved = inventoryRepo.save(inv);
            historyRepo.save(new InventoryHistory(saved.getId(), userId, delta));
            return saved;
        }).orElse(null);
    }

    public List<InventoryHistory> history(Long inventoryId) {
        return historyRepo.findByInventoryId(inventoryId);
    }
}
