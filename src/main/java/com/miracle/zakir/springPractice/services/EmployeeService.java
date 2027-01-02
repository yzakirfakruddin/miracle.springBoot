package com.miracle.zakir.springPractice.services;

import com.miracle.zakir.springPractice.dto.EmployeeDTO;
import com.miracle.zakir.springPractice.entities.EmployeeEntity;
import com.miracle.zakir.springPractice.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepositoryObj;
    private final ModelMapper modelMapperObj;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepositoryObj = employeeRepository;
        this.modelMapperObj = modelMapper;
    }

    public Optional<EmployeeDTO> getEmployeeById(Long id) {
        return employeeRepositoryObj.findById(id).map(employeeEntity -> modelMapperObj.map(employeeEntity, EmployeeDTO.class));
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

    public EmployeeDTO updateEmployeeById(Long id, EmployeeDTO employeeDTO) {
        EmployeeEntity employeeEntity = modelMapperObj.map(employeeDTO, EmployeeEntity.class);
        employeeEntity.setId(id);
        return modelMapperObj.map(employeeRepositoryObj.save(employeeEntity), EmployeeDTO.class);

    }

    public Optional<EmployeeDTO> deleteEmployeeById(Long id) {
        if (!employeeRepositoryObj.existsById(id)) return Optional.empty();
        if (!employeeRepositoryObj.findById(id).orElse(null).getIsActive()) return Optional.empty();
        Optional<EmployeeEntity> employeeEntity = employeeRepositoryObj.findById(id);
        employeeEntity.ifPresent(employeeEntity1 -> employeeEntity1.setIsActive(false));
        employeeEntity.ifPresent(employeeRepositoryObj::save);
        return employeeEntity.map(employeeEntity1 -> modelMapperObj.map(employeeEntity1, EmployeeDTO.class));
    }

    public EmployeeDTO updatePartialEmployeeById(Long id, Map<String, Object> updates) {
        Boolean employeeExists = employeeRepositoryObj.findById(id).isPresent();
        if (!employeeExists) return null;
        EmployeeEntity employeeEntity = employeeRepositoryObj.findById(id).get();
        updates.forEach((key, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.getRequiredField(EmployeeEntity.class, key);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
        });
        employeeRepositoryObj.save(employeeEntity);
        return modelMapperObj.map(employeeEntity, EmployeeDTO.class);
    }
}
