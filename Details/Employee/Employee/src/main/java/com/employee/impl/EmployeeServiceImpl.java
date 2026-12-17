package com.employee.impl;

import com.employee.dto.EmployeeDto;
import com.employee.entity.Employee;
import com.employee.exception.BadRequestException;
import com.employee.exception.ResourceNotFoundException;
import com.employee.repository.EmployeeRepository;
import com.employee.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;


@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;



    public EmployeeServiceImpl(EmployeeRepository employeeRepository,ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
        if(employeeDto.getId() != null){
            throw new RuntimeException("employee already exists");
        }
        Employee entity = modelMapper.map(employeeDto, Employee.class);
        Employee savedEntity = employeeRepository.save(entity);
        return modelMapper.map(savedEntity,EmployeeDto.class);
    }

    @Override
    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {
        if(id == null || employeeDto.getId() == null){
            throw new BadRequestException("Please provide employee id");
        }
        if (!Objects.equals(id,employeeDto.getId())) {
            throw new BadRequestException("id mismatch");
        }
employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("employee not found with id: " +id));
        Employee entity = modelMapper.map(employeeDto, Employee.class);
        Employee updatedEmployee = employeeRepository.save(entity);
        return modelMapper.map(updatedEmployee,EmployeeDto.class);
    }


    @Override
    public EmployeeDto getSingleEmployee(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("employee not found id:"+id));
        return modelMapper.map(employee,EmployeeDto.class);
    }

    @Override
    public List<EmployeeDto> getAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();
        if(employees.isEmpty()){
            throw new ResourceNotFoundException("No response found");
        }
        return employees.stream().map(emp->modelMapper.map(emp,EmployeeDto.class)).toList();

    }

    @Override
    public EmployeeDto getEmployeeByEmpCodeAndCompanyName(String empCode, String companyName) {
      Employee employee = employeeRepository.findByEmpCodeAndCompanyName(empCode,companyName).orElseThrow(() ->
               new ResourceNotFoundException("Employee Not found with empCode:" + empCode+ "comapnyName:" + companyName));

        return modelMapper.map(employee,EmployeeDto.class);
    }
}
