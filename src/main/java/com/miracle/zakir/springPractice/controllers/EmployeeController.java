package com.miracle.zakir.springPractice.controllers;

import com.miracle.zakir.springPractice.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping(path = "/employee")
public class EmployeeController {

    @GetMapping(path = "{employeeId}")
    public Long getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        return id;
    }

    @GetMapping
    public String getEmployeeByAge(@RequestParam(name = "employeeAge") Integer age,
                                   @RequestParam(name = "employeeName", required = false) String name) {
        return "Hi ..." + age + " " + name+ "..";
    }

    @PostMapping
    public EmployeeDTO saveEmployee(@RequestBody EmployeeDTO employeeDTO) {
        employeeDTO.setId(121L);
        employeeDTO.setActive(true);
        employeeDTO.setDateOfJoining(LocalDate.now());
        return employeeDTO;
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
