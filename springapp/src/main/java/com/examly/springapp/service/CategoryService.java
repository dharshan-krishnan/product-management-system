package com.examly.springapp.service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepo categoryRepo;

    public Category add(Category c) {
        return categoryRepo.save(c);
    }

    public List<Category> getAll() {
        return categoryRepo.findAll();
    }

    public Category get(Long id) {
        return categoryRepo.findById(id).orElse(null);
    }

    public Category update(Long id, Category c) {
        return categoryRepo.findById(id).map(ex -> {
            if (c.getName() != null)
                ex.setName(c.getName());
            return categoryRepo.save(ex);
        }).orElse(null);
    }

    public boolean delete(Long id) {
        if (categoryRepo.existsById(id)) {
            categoryRepo.deleteById(id);
            return true;
        }
        return false;
    }
}