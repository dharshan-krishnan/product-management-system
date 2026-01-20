package com.examly.springapp.repository;

import com.examly.springapp.model.Inventory;
import com.examly.springapp.model.Product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// @Repository
// public interface InventoryRepo extends JpaRepository<Inventory, Long> {
//     Optional<Inventory> findByProductId(Integer productId);
//     }

@Repository
public interface InventoryRepo extends JpaRepository<Inventory, Long> {
    Optional<Inventory> findByProduct(Product product);
}
