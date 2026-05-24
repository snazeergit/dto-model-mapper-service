package com.wipro.config;

import com.wipro.dto.EmployeeResponseDTO;
import com.wipro.entity.Employee;
import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration.AccessLevel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// This class is responsible for configuring the ModelMapper bean used for mapping between entities and DTOs.
@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
       // Configure ModelMapper to enable field matching and set field access level to private
        modelMapper.getConfiguration()
                // Enable field matching to allow mapping between fields with the same name
                .setFieldMatchingEnabled(true)
                // Set field access level to private to allow ModelMapper to access private fields directly
                .setFieldAccessLevel(AccessLevel.PRIVATE);

        // Custom mapping for Employee to EmployeeResponseDTO
        modelMapper.typeMap(Employee.class, EmployeeResponseDTO.class)
                .addMappings(mapper -> {
                    // Example of custom mapping: mapping 'name' field in Employee to 'empName' in EmployeeResponseDTO
                    mapper.map(Employee::getName,
                            EmployeeResponseDTO::setEmpName);

                    // Example of custom mapping: mapping 'department' field in Employee to 'empDepartment' in EmployeeResponseDTO
                    mapper.map(Employee::getDepartment,
                            EmployeeResponseDTO::setEmpDepartment);

                    // More custom mappings can be added here

                });
        return modelMapper;
    }
}