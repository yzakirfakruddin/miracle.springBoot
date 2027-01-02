package com.miracle.zakir.springPractice.controllers;

import com.miracle.zakir.springPractice.dto.EmployeeDTO;
import com.miracle.zakir.springPractice.services.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(path = "/employee")
public class EmployeeController {

    private final EmployeeService employeeServiceObj;

    public EmployeeController(EmployeeService employeeServiceObj) {
        this.employeeServiceObj = employeeServiceObj;
    }

    @GetMapping(path = "{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        Optional<EmployeeDTO> employeeDTO = employeeServiceObj.getEmployeeById(id);
//        return employeeDTO.map(employeeDTO1 -> ResponseEntity.ok(employeeDTO1)).orElse(ResponseEntity.notFound().build());
        return employeeDTO.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }


    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        return ResponseEntity.ok(employeeServiceObj.getAllEmployees());
//        return employeeServiceObj.getAllEmployees();
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> saveEmployee(@RequestBody EmployeeDTO employeeDTO) {
        return new ResponseEntity<>(employeeServiceObj.saveEmployee(employeeDTO), HttpStatus.CREATED);
//        return employeeServiceObj.saveEmployee(employeeDTO);
    }

    @PutMapping(path = "{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@PathVariable(name = "employeeId") Long id, @RequestBody EmployeeDTO employeeDTO) {
        return ResponseEntity.ok(employeeServiceObj.updateEmployeeById(id,employeeDTO));
    }

    @DeleteMapping(path = "{employeeId}")
    public ResponseEntity<EmployeeDTO> deleteEmployeeById(@PathVariable(name = "employeeId") Long id) {
        Optional<EmployeeDTO> employeeDTO = employeeServiceObj.deleteEmployeeById(id);
        return employeeDTO.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping(path = "{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployeeById(@PathVariable(name = "employeeId") Long id, @RequestBody Map<String, Object> updates) {
        EmployeeDTO employeeDTO = employeeServiceObj.updatePartialEmployeeById(id, updates);
        if (employeeDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDTO);
    }
}
