package com.example.suppliercrud.controller;

import com.example.suppliercrud.Supplier;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin(origins = "*")
public class SupplierController {

    List<Supplier> suppliers = new ArrayList<>();
    int counter = 1;

    @GetMapping("/suppliers")
    public List<Supplier> getAll() {
        return suppliers;
    }

    @PostMapping(value = "/suppliers", consumes = "application/json")
    public Supplier add(@RequestBody Supplier s) {
        s.setId(counter++);
        suppliers.add(s);
        return s;
    }

    @PutMapping(value = "/suppliers/{id}", consumes = "application/json")
    public Supplier update(@PathVariable int id, @RequestBody Supplier s) {
        for (Supplier sp : suppliers) {
            if (sp.getId() == id) {
                sp.setName(s.getName());
                sp.setContact(s.getContact());
                return sp;
            }
        }
        return null;
    }

    @DeleteMapping("/suppliers/{id}")
    public String delete(@PathVariable int id) {
        suppliers.removeIf(sp -> sp.getId() == id);
        return "Deleted";
    }
}
