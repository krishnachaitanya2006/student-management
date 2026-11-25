package com.krishna.studentmanagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import com.krishna.studentmanagement.model.Course;


public class CreateStudentRequest 
{
    @NotBlank(message="name cannot be blank")
    private String name;

    @Min(value = 1, message="age cannot be less that 1")
    private int age;

    @Min(1)
    private int courseId;

    //setters
    public void setName(String name)
    {
        this.name = name;
    }

    public void setAge(int age)
    {
        this.age = age;
    }

    public void setCourse(int courseId)
    {
        this.courseId = courseId;
    }

    //getters
    public String getName()
    {
        return this.name;
    }

    public int getAge()
    {
        return this.age;
    }

    public int getCourseId()
    {
        return this.courseId;
    }
    
}
