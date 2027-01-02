package com.miracle.zakir.springPractice.controllers;

import com.miracle.zakir.springPractice.dto.EmployeeDTO;
import com.miracle.zakir.springPractice.entities.EmployeeEntity;
import com.miracle.zakir.springPractice.repositories.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path = "/employee")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping(path = "{employeeId}")
    public EmployeeEntity getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @GetMapping
    public List<EmployeeEntity> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @PostMapping
    public EmployeeEntity saveEmployee(@RequestBody EmployeeEntity employee) {
        employee.setIsActive(true);
        employee.setDateOfJoining(LocalDate.now());
        employeeRepository.save(employee);
        return employee;
    }

    @PutMapping
    public String updateEmployee() {
        return "Hi form Put";
    }

    @PatchMapping
    public String updateEmployee(@RequestBody EmployeeDTO employeeDTO) {
        return "Hi form Patch";
    }
}
