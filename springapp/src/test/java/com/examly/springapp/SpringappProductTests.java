package com.examly.springapp;

import java.io.File;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = SpringappApplication.class)
@AutoConfigureMockMvc
public class SpringappProductTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void controller_test_Add_Product() throws Exception {
        String productJson = "{\"productName\":\"Test Product\",\"productCategory\":\"Electronics\",\"supplierPhone\":\"9876543210\",\"manufactureDate\":\"2023-12-01\",\"productType\":\"Raw Material\",\"lastSuppliedTo\":\"Client A\"}";

        mockMvc.perform(post("/addProduct")
                .contentType(MediaType.APPLICATION_JSON)
                .content(productJson)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void controller_test_Get_All_Products() throws Exception {
        mockMvc.perform(get("/getAllProduct")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    // === Directory and File Checks ===

    @Test
    public void controller_test_Controller_Directory_Exists() {
        File directory = new File("src/main/java/com/examly/springapp/controller");
        assertTrue(directory.exists() && directory.isDirectory());
    }

    @Test
    public void controller_test_ProductController_File_Exists() {
        File file = new File("src/main/java/com/examly/springapp/controller/ProductController.java");
        assertTrue(file.exists() && file.isFile());
    }

    @Test
    public void entity_test_Model_Directory_Exists() {
        File directory = new File("src/main/java/com/examly/springapp/model");
        assertTrue(directory.exists() && directory.isDirectory());
    }

    @Test
    public void entity_test_Product_File_Exists() {
        File file = new File("src/main/java/com/examly/springapp/model/Product.java");
        assertTrue(file.exists() && file.isFile());
    }

    @Test
    public void repository_test_Repository_Directory_Exists() {
        File directory = new File("src/main/java/com/examly/springapp/repository");
        assertTrue(directory.exists() && directory.isDirectory());
    }

    @Test
    public void service_test_Service_Directory_Exists() {
        File directory = new File("src/main/java/com/examly/springapp/service");
        assertTrue(directory.exists() && directory.isDirectory());
    }

    @Test
    public void config_test_Configuration_Directory_Exists() {
        File directory = new File("src/main/java/com/examly/springapp/configuration");
        assertTrue(directory.exists() && directory.isDirectory());
    }

    // === Class Existence Checks ===

    @Test
    public void controller_test_ProductController_Class_Exists() {
        checkClassExists("com.examly.springapp.controller.ProductController");
    }

    @Test
    public void repository_test_ProductRepo_Class_Exists() {
        checkClassExists("com.examly.springapp.repository.ProductRepo");
    }

    @Test
    public void service_test_ProductService_Class_Exists() {
        checkClassExists("com.examly.springapp.service.ProductService");
    }

    @Test
    public void entity_test_ProductModel_Class_Exists() {
        checkClassExists("com.examly.springapp.model.Product");
    }

    // === Field Existence Checks in Product Model ===

    @Test
    public void entity_test_Product_Model_Has_productId_Field() {
        checkFieldExists("com.examly.springapp.model.Product", "productId");
    }

    @Test
    public void entity_test_Product_Model_Has_productName_Field() {
        checkFieldExists("com.examly.springapp.model.Product", "productName");
    }

    @Test
    public void entity_test_Product_Model_Has_productCategory_Field() {
        checkFieldExists("com.examly.springapp.model.Product", "productCategory");
    }

    @Test
    public void entity_test_Product_Model_Has_supplierPhone_Field() {
        checkFieldExists("com.examly.springapp.model.Product", "supplierPhone");
    }

    @Test
    public void entity_test_Product_Model_Has_manufactureDate_Field() {
        checkFieldExists("com.examly.springapp.model.Product", "manufactureDate");
    }

    @Test
    public void entity_test_Product_Model_Has_productType_Field() {
        checkFieldExists("com.examly.springapp.model.Product", "productType");
    }

    @Test
    public void entity_test_Product_Model_Has_lastSuppliedTo_Field() {
        checkFieldExists("com.examly.springapp.model.Product", "lastSuppliedTo");
    }

    // === Repository Interface Check ===

    @Test
    public void repository_test_ProductRepo_Extends_JpaRepository() {
        checkClassImplementsInterface("com.examly.springapp.repository.ProductRepo", "org.springframework.data.jpa.repository.JpaRepository");
    }

    // === Shared Utility Methods ===

    private void checkClassExists(String className) {
        try {
            Class.forName(className);
        } catch (ClassNotFoundException e) {
            fail("Class " + className + " does not exist.");
        }
    }

    private void checkFieldExists(String className, String fieldName) {
        try {
            Class<?> clazz = Class.forName(className);
            clazz.getDeclaredField(fieldName);
        } catch (ClassNotFoundException | NoSuchFieldException e) {
            fail("Field " + fieldName + " in class " + className + " does not exist.");
        }
    }

    private void checkClassImplementsInterface(String className, String interfaceName) {
        try {
            Class<?> clazz = Class.forName(className);
            Class<?> interfaceClazz = Class.forName(interfaceName);
            assertTrue(interfaceClazz.isAssignableFrom(clazz));
        } catch (ClassNotFoundException e) {
            fail("Class " + className + " or interface " + interfaceName + " does not exist.");
        }
    }
}
