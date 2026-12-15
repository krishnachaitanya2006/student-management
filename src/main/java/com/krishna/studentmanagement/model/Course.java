package com.krishna.studentmanagement.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "courses")
public class Course {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true, nullable = false)
    private String courseName;


    public Course () {

    }
    
    public Course(String courseName) {
        this.courseName = courseName;
    }

    //setters
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseId(int id) {
        this.id = id;
    }

    //getters
    public String getCourseName() {
        return this.courseName;
    }

    public int getCourseId() {
        return this.id;
    }

    

    
}
