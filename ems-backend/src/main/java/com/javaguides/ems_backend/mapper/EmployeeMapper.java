package com.javaguides.ems_backend.mapper;

import com.javaguides.ems_backend.dto.EmployeeDto;
import com.javaguides.ems_backend.entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto mapToDto(Employee employee){
        EmployeeDto employeeDto= new EmployeeDto(
                employee.getFirstName(), employee.getLastName(), employee.getEmail());
        return employeeDto;
    }

    public static Employee mapToEntity(EmployeeDto employeeDto){
        Employee employee= new Employee();
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        employee.setEmail(employeeDto.getEmail());
        return employee;
    }
}
