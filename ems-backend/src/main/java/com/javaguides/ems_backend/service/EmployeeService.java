package com.javaguides.ems_backend.service;

import com.javaguides.ems_backend.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {

    public EmployeeDto addEmployee(EmployeeDto employeeDto);

    public EmployeeDto getEmployeeById(Long id);

    public List<EmployeeDto> getAllEmployees();

    public EmployeeDto updateEmployee(long id,EmployeeDto employeeDto);

    public String deleteEmployee(long id);
}
