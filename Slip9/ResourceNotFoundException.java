// Exception Handling

package com.example.hrapp.exception;

public class ResourceNotFoundException extends RuntimeException 
{
    public ResourceNotFoundException(String message) 
	{
        super(message);
    }
}
