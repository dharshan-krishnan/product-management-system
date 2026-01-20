package com.examly.springapp.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // // Keep it simple: link by productId — avoids breaking the legacy Product entity
    // @Column(nullable = false, unique = true)
    // private Integer productId;

    private Integer stockLevel = 0;
    private Integer minStockLevel = 0;

    @OneToOne
    @JoinColumn(name = "product_id", unique = true)
    @JsonIgnore
    private Product product;

    public Inventory() {
    }

    public Inventory( Integer stockLevel, Integer minStockLevel) {
        // this.productId = productId;
        this.stockLevel = stockLevel;
        this.minStockLevel = minStockLevel;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // public Integer getProductId() {
    //     return productId;
    // }

    // public void setProductId(Integer productId) {
    //     this.productId = productId;
    // }

    public Integer getStockLevel() {
        return stockLevel;
    }

    public void setStockLevel(Integer stockLevel) {
        this.stockLevel = stockLevel;
    }

    public Integer getMinStockLevel() {
        return minStockLevel;
    }

    public void setMinStockLevel(Integer minStockLevel) {
        this.minStockLevel = minStockLevel;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
