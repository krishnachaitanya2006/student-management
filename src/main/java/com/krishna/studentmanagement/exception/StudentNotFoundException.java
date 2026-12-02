package com.krishna.studentmanagement.exception;

//import  com.krishna.studentmanagement.exception.GlobalExceptionHandler;

public class StudentNotFoundException extends ResourceNotFoundException
{
    public StudentNotFoundException(String message)
    {
        super(message);
    }
}
