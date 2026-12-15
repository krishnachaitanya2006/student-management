package com.krishna.studentmanagement.mapper;

import com.krishna.studentmanagement.dto.CourseResponse;
import com.krishna.studentmanagement.dto.CourseRequest;
import com.krishna.studentmanagement.model.Course;

import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    //course entity -> response
    public CourseResponse toResponse(Course course) {

        CourseResponse courseResponse = new CourseResponse(course.getCourseId(), course.getCourseName());

        return courseResponse;

    }

    //request -> entity
    public Course toEntity(CourseRequest courseRequest) {
        
        return new Course(courseRequest.getCourseName());

    }
    
}
