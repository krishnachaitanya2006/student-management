package com.krishna.studentmanagement.dto;

public class CourseResponse {

    private int courseId;
    private String courseName;

    public CourseResponse(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCourseId() {
        return courseId;
    }


    
}
