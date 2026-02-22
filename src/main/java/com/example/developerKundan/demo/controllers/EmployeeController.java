package com.example.developerKundan.demo.controllers;
//Operation
//GET /employee
//POST /employee
//DELETE /employee/{id}

import com.example.developerKundan.demo.dto.EmployeeDTO;
import com.example.developerKundan.demo.services.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @GetMapping(path = "/{id}")
    public EmployeeDTO getEmployeeById(@PathVariable Long id){
      //  return new EmployeeDTO(id, "Kundan", LocalDate.of(2024, 01, 12), true);
        return employeeService.getEmployeeById(id);
    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO employeeDTO) {

        return employeeService.createNewEmployee(employeeDTO);
    }

    @DeleteMapping(path="/{id}")
    public boolean deleteEmployeeById(@PathVariable Long id){
        return employeeService.deleteEmployeeById(id);
    }
}
