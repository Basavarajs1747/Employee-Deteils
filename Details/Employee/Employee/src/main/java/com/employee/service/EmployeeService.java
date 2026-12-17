package com.employee.service;

import com.employee.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {

    EmployeeDto saveEmployee(EmployeeDto employeeDto);

    EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);
    EmployeeDto getSingleEmployee(Long id);
    List<EmployeeDto> getAllEmployee();

    EmployeeDto getEmployeeByEmpCodeAndCompanyName(String empCode, String companyName);
}
