package com.examly.springapp.model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class InventoryHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long inventoryId;

    private Long userId; // optional: who made the adjustment
    private Integer adjustmentAmount;
    private LocalDateTime timestamp = LocalDateTime.now();

    public InventoryHistory() {
    }

    public InventoryHistory(Long inventoryId, Long userId, Integer adjustmentAmount) {
        this.inventoryId = inventoryId;
        this.userId = userId;
        this.adjustmentAmount = adjustmentAmount;
    }

    public Long getId() {
        return id;
    }

    public Long getInventoryId() {
        return inventoryId;
    }

    public void setInventoryId(Long inventoryId) {
        this.inventoryId = inventoryId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getAdjustmentAmount() {
        return adjustmentAmount;
    }

    public void setAdjustmentAmount(Integer adjustmentAmount) {
        this.adjustmentAmount = adjustmentAmount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    
}
