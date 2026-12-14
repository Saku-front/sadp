// DTO

package com.example.hrapp.dto;

import jakarta.validation.constraints.*;

public record EmployeeDTO(
    @NotBlank(message = "First name is required") String firstName,
    @NotBlank(message = "Last name is required") String lastName,
    @Email(message = "Invalid email") String email,
    @NotBlank(message = "Department is required") String department
) 
{
}
