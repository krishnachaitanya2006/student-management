package com.krishna.studentmanagement.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

//service
import com.krishna.studentmanagement.service.CourseService;

//model
import com.krishna.studentmanagement.model.Course;
import com.krishna.studentmanagement.dto.CourseRequest;

//dto
import com.krishna.studentmanagement.dto.CourseResponse;
import com.krishna.studentmanagement.dto.UpdateCourseRequest;
import com.krishna.studentmanagement.dto.CourseRequest;

//
import jakarta.validation.Valid;


//list
import java.util.List;


@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<CourseResponse> getAllCourses() {

        return courseService.getAllCourses();

    }

    @GetMapping("/{id}")
    public CourseResponse getCourseByid(@PathVariable int id) {
        
        return courseService.getCourseByid(id);
    }

    @PostMapping
    public CourseResponse addCourse(@Valid @RequestBody CourseRequest request) {
        return courseService.addCourse(request);
    }

    @PutMapping("/{id}")
    public CourseResponse updateCourse(
        @PathVariable int id,
        @Valid @RequestBody UpdateCourseRequest request) {

        return courseService.updateCourse(request, id);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable int id) {

        courseService.deleteCourse(id);
    }




    
}
