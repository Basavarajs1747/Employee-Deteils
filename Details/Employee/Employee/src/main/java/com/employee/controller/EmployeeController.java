package com.employee.controller;

import com.employee.dto.EmployeeDto;
import com.employee.exception.MissingParameterException;
import com.employee.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @PostMapping("/save")
    public ResponseEntity<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeeDto){
        EmployeeDto response = employeeService.saveEmployee(employeeDto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateEmployee(@RequestBody EmployeeDto employeeDto,@PathVariable Long id){
      EmployeeDto response=  employeeService.updateEmployee(id,employeeDto);
        return new ResponseEntity<>("employee updated successfully",HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getSingleEmployee(@PathVariable Long id){
        EmployeeDto response = employeeService.getSingleEmployee(id);
return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<Iterable<EmployeeDto>> getAllEmployees(){
        Iterable<EmployeeDto> response = employeeService.getAllEmployee();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
    @GetMapping("/empcode-comapnyName")
    public ResponseEntity<EmployeeDto> getEmployeeByEmpCodeAndCompanyName(@RequestParam(required = false )String empCode,
                                                                          @RequestParam(required = false)String companyName) {
        List<String> missingParameters = new ArrayList<>();
        if (empCode == null || empCode.trim().isEmpty()) {
            missingParameters.add("empcode");
        }
        if (companyName == null || companyName.trim().isEmpty()) {
            missingParameters.add("companyName");
        }
        if(!missingParameters.isEmpty()){
            String finalMessage = missingParameters.stream().collect(Collectors.joining(","));
            throw new MissingParameterException(
                    "Please provide " + finalMessage,
                    HttpStatus.BAD_REQUEST
            );
        }
        EmployeeDto response = employeeService.getEmployeeByEmpCodeAndCompanyName(empCode,companyName);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
 }
