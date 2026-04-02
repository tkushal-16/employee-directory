package com.java.employeedirectory.controller;

import com.java.employeedirectory.respository.model.Employee;
import com.java.employeedirectory.service.EmployeesService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.constraints.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/employees")
public class EmployeesController {

    @Autowired
    private EmployeesService service;

    @GetMapping("/list")
    public List<Employee> getAll() {
        return service.getAll();
    }

    @PostMapping("/add")
    public Employee add(@Valid @RequestBody Employee emp) {
        return service.save(emp);
    }

    @PutMapping("/update")
    public Employee update(@Valid @RequestBody Employee emp) {
        return service.update(emp);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}
