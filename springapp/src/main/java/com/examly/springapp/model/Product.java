package com.examly.springapp.model;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;



@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productId;
    private String productName;
    private String productCategory;
    private String supplierPhone;
    private String manufactureDate;
    private String productType;
    private String lastSuppliedTo;

    @ManyToOne
    @JoinColumn(name = "category_id")
    @JsonIgnore // prevents breaking old JSON output
    private Category category;

    @OneToOne(mappedBy = "product", cascade = CascadeType.ALL)
    @JsonIgnore
    private Inventory inventory;

    public Product() {
    }

    public Product(int productId, String productName, String productCategory, String supplierPhone,
            String manufactureDate, String productType, String lastSuppliedTo) {
        this.productId = productId;
        this.productName = productName;
        this.productCategory = productCategory;
        this.supplierPhone = supplierPhone;
        this.manufactureDate = manufactureDate;
        this.productType = productType;
        this.lastSuppliedTo = lastSuppliedTo;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public String getSupplierPhone() {
        return supplierPhone;
    }

    public void setSupplierPhone(String supplierPhone) {
        this.supplierPhone = supplierPhone;
    }

    public String getManufactureDate() {
        return manufactureDate;
    }

    public void setManufactureDate(String manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getLastSuppliedTo() {
        return lastSuppliedTo;
    }

    public void setLastSuppliedTo(String lastSuppliedTo) {
        this.lastSuppliedTo = lastSuppliedTo;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
        if(inventory!=null){
            inventory.setProduct(this);
        }
    }

    
}
