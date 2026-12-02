package com.krishna.studentmanagement.exception;

//import  com.krishna.studentmanagement.exception.ResourceNotFoundException;

public class CourseNotFoundException extends ResourceNotFoundException {

    public CourseNotFoundException(String message){
        super(message);
    }
    
}
