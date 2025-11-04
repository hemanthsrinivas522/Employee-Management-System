package com.javaguides.ems_backend.service.Impl;

import com.javaguides.ems_backend.dto.EmployeeDto;
import com.javaguides.ems_backend.entity.Employee;
import com.javaguides.ems_backend.exception.ResourceNotFoundException;
import com.javaguides.ems_backend.mapper.EmployeeMapper;
import com.javaguides.ems_backend.repository.EmployeeRespository;
import com.javaguides.ems_backend.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRespository employeeRespository;

    public EmployeeServiceImpl(EmployeeRespository employeeRespository) {
        this.employeeRespository = employeeRespository;
    }

    @Override
    public EmployeeDto addEmployee(EmployeeDto employeeDto) {
        Employee employee= EmployeeMapper.mapToEntity(employeeDto);
        Employee saved=employeeRespository.save(employee);
        return EmployeeMapper.mapToDto(saved);
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Employee employee=employeeRespository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee",
                "Id",id));
        return EmployeeMapper.mapToDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees=employeeRespository.findAll();
//        List<EmployeeDto> employeeDtos= new ArrayList<>();
//        for(Employee employee: employees){
//            employeeDtos.add(EmployeeMapper.mapToDto(employee));
//        }
//        return employeeDtos;
        return employees.stream().map(employee ->
                EmployeeMapper.mapToDto(employee)).collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(long id,EmployeeDto employeeDto) {
        Employee employee=employeeRespository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee","Id",id));
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        employee.setEmail(employeeDto.getEmail());
        Employee updated=employeeRespository.save(employee);
        return EmployeeMapper.mapToDto(updated);
    }

    @Override
    public String deleteEmployee(long id) {
        Employee employee=employeeRespository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee","Id",id));
        employeeRespository.delete(employee);
        return "Employee Deleted Succesfully";
    }
}
