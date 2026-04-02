package com.java.employeedirectory.service;

import com.java.employeedirectory.respository.EmployeesRepository;
import com.java.employeedirectory.respository.model.Employee;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class EmployeesService {

    @Autowired
    private EmployeesRepository employeesRepository;

    public List<Employee> getAll() {
        return employeesRepository.findAll();
    }

    public Employee save(Employee emp) {
        return employeesRepository.save(emp);
    }

    public void delete(int id) {
        employeesRepository.deleteById(id);
    }

    public Employee update(Employee emp) {
        return employeesRepository.save(emp);
    }
}