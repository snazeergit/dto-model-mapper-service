package com.wipro.service;

import com.wipro.dto.EmployeeRequestDTO;
import com.wipro.dto.EmployeeResponseDTO;
import com.wipro.dto.EmployeeSummaryDTO;
import com.wipro.entity.Employee;
import com.wipro.exception.EmployeeNotFoundException;
import com.wipro.mapper.EmployeeMapper;
import com.wipro.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for managing Employee entities using ModelMapper for DTO conversions.
 */
@Service
public class EmployeeServiceImpl implements IEmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private EmployeeMapper mapper;

    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto) {
        // Map EmployeeRequestDTO to Employee entity using ModelMapper
        Employee employee = mapper.mapToEntity(dto);
        // Set the date of joining to the current date
        employee.setDateOfJoining(java.time.LocalDate.now());
        // Save the employee entity to the database
        Employee saved = employeeRepository.save(employee);
        // Map the saved Employee entity to EmployeeResponseDTO using ModelMapper
        return mapper.mapToResponseDTO(saved);
    }

    @Override
    public EmployeeResponseDTO getEmployee(Long id) {
        // Retrieve the employee entity from the database
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee with id " + id + " not found"));
        // Map the retrieved Employee entity to EmployeeResponseDTO using ModelMapper
        return mapper.mapToResponseDTO(employee);
    }

    @Override
    public List<EmployeeSummaryDTO> getAllEmployees() {
        // Retrieve all employee entities from the database
        List<Employee> employees=employeeRepository.findAll();
        // Map the list of Employee entities to a list of EmployeeSummaryDTOs using ModelMapper
        return mapper.mapToSummaryDTO(employees);
    }

}
