// Controller

package com.example.hrapp.controller;

import com.example.hrapp.dto.EmployeeDTO;
import com.example.hrapp.model.Employee;
import com.example.hrapp.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController 
{

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) 
	{
        this.service = service;
    }

    @PostMapping
    public Employee create(@Valid @RequestBody EmployeeDTO dto) 
	{
        return service.createEmployee(dto);
    }

    @GetMapping
    public List<Employee> getAll() 
	{
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) 
	{
        return service.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @Valid @RequestBody EmployeeDTO dto) 
	{
        return service.updateEmployee(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) 
	{
        service.deleteEmployee(id);
    }
}
