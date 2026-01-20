package com.examly.springapp.service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {
    @Autowired
    private SupplierRepo supplierRepo;

    public Supplier add(Supplier s) {
        return supplierRepo.save(s);
    }

    public List<Supplier> getAll() {
        return supplierRepo.findAll();
    }

    public Supplier get(Long id) {
        return supplierRepo.findById(id).orElse(null);
    }

    public Supplier update(Long id, Supplier s) {
        return supplierRepo.findById(id).map(ex -> {
            if (s.getName() != null)
                ex.setName(s.getName());
            if (s.getContactPerson() != null)
                ex.setContactPerson(s.getContactPerson());
            if (s.getEmail() != null)
                ex.setEmail(s.getEmail());
            if (s.getPhoneNumber() != null)
                ex.setPhoneNumber(s.getPhoneNumber());
            return supplierRepo.save(ex);
        }).orElse(null);
    }

    public boolean delete(Long id) {
        if (supplierRepo.existsById(id)) {
            supplierRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
