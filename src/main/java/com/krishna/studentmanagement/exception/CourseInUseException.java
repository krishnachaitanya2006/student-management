package com.krishna.studentmanagement.exception;

public class CourseInUseException extends RuntimeException {
    public CourseInUseException(String message) {
        super(message);
    }
    
}
