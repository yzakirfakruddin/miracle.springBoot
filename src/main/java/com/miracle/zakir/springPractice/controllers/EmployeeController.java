package com.miracle.zakir.springPractice.controllers;

import com.miracle.zakir.springPractice.dto.EmployeeDTO;
import com.miracle.zakir.springPractice.services.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/employee")
public class EmployeeController {

    private final EmployeeService employeeServiceObj;

    public EmployeeController(EmployeeService employeeServiceObj) {
        this.employeeServiceObj = employeeServiceObj;
    }

    @GetMapping(path = "{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        return employeeServiceObj.getEmployeeById(id);
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees() {
        return employeeServiceObj.getAllEmployees();
    }

    @PostMapping
    public EmployeeDTO saveEmployee(@RequestBody EmployeeDTO employeeDTO) {
        return employeeServiceObj.saveEmployee(employeeDTO);
    }

//    @PutMapping
//    public String updateEmployee() {
//        return "Hi form Put";
//    }
//
//    @PatchMapping
//    public String updateEmployee(@RequestBody EmployeeDTO employeeDTO) {
//        return "Hi form Patch";
//    }
}
