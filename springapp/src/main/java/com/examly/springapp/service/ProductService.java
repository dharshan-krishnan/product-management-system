// package com.examly.springapp.service;

// import java.util.List;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
// import com.examly.springapp.exception.InvalidPhoneException;
// import com.examly.springapp.model.Product;
// import com.examly.springapp.repository.ProductRepo;

// @Service
// public class ProductService {
//     @Autowired
//     private ProductRepo productRepo;
//     public Product addProduct(Product product) {
//         if (!product.getSupplierPhone().matches("\\d{10}")) {
//             throw new InvalidPhoneException("Supplier phone is invalid");
//         }
//         return productRepo.save(product);
//     }
//     public List<Product> getAllProducts() {
//         return productRepo.findAll();
//     }
//     public Product updateProduct(int id, Product updatedProduct) {
//         Product existing = productRepo.findById(id).orElse(null);
//         if (existing != null) {
//             existing.setProductName(updatedProduct.getProductName());
//             existing.setProductCategory(updatedProduct.getProductCategory());
//             existing.setSupplierPhone(updatedProduct.getSupplierPhone());
//             existing.setManufactureDate(updatedProduct.getManufactureDate());
//             existing.setProductType(updatedProduct.getProductType());
//             existing.setLastSuppliedTo(updatedProduct.getLastSuppliedTo());
//             return productRepo.save(existing);
//         }
//         return null;
//     }
//     public void deleteProduct(int id) {
//         productRepo.deleteById(id);
//     }
// }

package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.exception.InvalidPhoneException;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.Category;
import com.examly.springapp.model.Inventory;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.repository.InventoryRepo;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private InventoryRepo inventoryRepo;

    // Old method - unchanged so old tests will pass
    public Product addProduct(Product product) {
        if (!product.getSupplierPhone().matches("\\d{10}")) {
            throw new InvalidPhoneException("Supplier phone is invalid");
        }
        return productRepo.save(product);
    }

    // New method - handles Category and Inventory
    public Product addProductWithDetails(Product product, Category category, Inventory inventory) {
        if (!product.getSupplierPhone().matches("\\d{10}")) {
            throw new InvalidPhoneException("Supplier phone is invalid");
        }

        // Save category first
        Category savedCategory = categoryRepo.save(category);
        product.setCategory(savedCategory);

        // Save product next
        Product savedProduct = productRepo.save(product);

        // Save inventory linked to product
        inventory.setProduct(savedProduct);
        inventoryRepo.save(inventory);

        return savedProduct;
    }

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    // Update - backward compatible
    public Product updateProduct(int id, Product updatedProduct) {
        Product existing = productRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setProductName(updatedProduct.getProductName());
            existing.setProductCategory(updatedProduct.getProductCategory());
            existing.setSupplierPhone(updatedProduct.getSupplierPhone());
            existing.setManufactureDate(updatedProduct.getManufactureDate());
            existing.setProductType(updatedProduct.getProductType());
            existing.setLastSuppliedTo(updatedProduct.getLastSuppliedTo());

            // Optional: Update category/inventory if provided
            if (updatedProduct.getCategory() != null) {
                categoryRepo.save(updatedProduct.getCategory());
                existing.setCategory(updatedProduct.getCategory());
            }

            if (updatedProduct.getInventory() != null) {
                Inventory inv = updatedProduct.getInventory();
                inv.setProduct(existing);
                inventoryRepo.save(inv);
            }

            return productRepo.save(existing);
        }
        return null;
    }

    public Product getProductById(Integer id) {
        return productRepo.findById(id).orElse(null);
    }

    public void deleteProduct(int id) {
        productRepo.deleteById(id);
    }

}
