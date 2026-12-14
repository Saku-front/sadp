// Service

package com.example.hrapp.service;

import com.example.hrapp.dto.EmployeeDTO;
import com.example.hrapp.model.Employee;
import com.example.hrapp.repository.EmployeeRepository;
import com.example.hrapp.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService 
{

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) 
	{
        this.repo = repo;
    }

    public Employee createEmployee(EmployeeDTO dto) 
	{
        if (repo.existsByEmail(dto.email())) 
		{
            throw new IllegalArgumentException("Email already in use.");
        }

        Employee employee = Employee.builder()
                .firstName(dto.firstName())
                .lastName(dto.lastName())
                .email(dto.email())
                .department(dto.department())
                .build();

        return repo.save(employee);
    }

    public List<Employee> getAllEmployees() 
	{
        return repo.findAll();
    }

    public Employee getEmployeeById(Long id) 
	{
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    public Employee updateEmployee(Long id, EmployeeDTO dto) 
	{
        Employee employee = getEmployeeById(id);

        employee.setFirstName(dto.firstName());
        employee.setLastName(dto.lastName());
        employee.setEmail(dto.email());
        employee.setDepartment(dto.department());

        return repo.save(employee);
    }

    public void deleteEmployee(Long id) 
	{
        if (!repo.existsById(id)) 
		{
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
        repo.deleteById(id);
    }
}
