package com.examly.springapp.repository;

import com.examly.springapp.model.InventoryHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryHistoryRepo extends JpaRepository<InventoryHistory, Long> {
    List<InventoryHistory> findByInventoryId(Long inventoryId);
    }
    