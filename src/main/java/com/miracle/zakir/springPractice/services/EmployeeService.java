package com.miracle.zakir.springPractice.services;

import com.miracle.zakir.springPractice.dto.EmployeeDTO;
import com.miracle.zakir.springPractice.entities.EmployeeEntity;
import com.miracle.zakir.springPractice.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepositoryObj;
    private final ModelMapper modelMapperObj;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepositoryObj = employeeRepository;
        this.modelMapperObj = modelMapper;
    }

    public EmployeeDTO getEmployeeById(Long id) {
        return modelMapperObj.map(employeeRepositoryObj.findById(id).orElse(null), EmployeeDTO.class);
    }

    public List<EmployeeDTO> getAllEmployees() {
        List<EmployeeEntity> employeeEntities = employeeRepositoryObj.findAll();
        return employeeEntities
                .stream()
                .map(employeeEntity -> modelMapperObj.map(employeeEntity, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO) {
        EmployeeEntity employeeEntity = modelMapperObj.map(employeeDTO, EmployeeEntity.class);
        employeeEntity.setIsActive(true);
        employeeEntity.setDateOfJoining(LocalDate.now());
        EmployeeEntity employee = employeeRepositoryObj.save(employeeEntity);
        return modelMapperObj.map(employee, EmployeeDTO.class);
    }
}
