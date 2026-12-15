package com.krishna.studentmanagement.service;

//service
import org.springframework.stereotype.Service;

//list
import java.util.List;

//repo
import com.krishna.studentmanagement.repository.CourseRepository;
import com.krishna.studentmanagement.repository.StudentRepository;

//entities and dtos
import com.krishna.studentmanagement.model.Course;
import com.krishna.studentmanagement.dto.CourseResponse;
import com.krishna.studentmanagement.dto.CourseRequest;
import com.krishna.studentmanagement.dto.UpdateCourseRequest;


//mapper
import com.krishna.studentmanagement.mapper.CourseMapper;

//exceptions
import com.krishna.studentmanagement.exception.CourseNotFoundException;
import com.krishna.studentmanagement.exception.CourseAlreadyExistsException;
import com.krishna.studentmanagement.exception.CourseInUseException;

@Service
public class CourseService {
    
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final CourseMapper courseMapper;

    CourseService(CourseRepository courseRepository, CourseMapper courseMapper, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.courseMapper = courseMapper;
    }

    //GET all
    public List<CourseResponse> getAllCourses() {

        //List<Course> courses = courseRepository.findAll();

        return courseRepository.findAll()
                .stream()
                .map(courseMapper::toResponse)
                .toList();

    }
 

    //GET by id
    public CourseResponse getCourseByid(int id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(
                    "Course not found with id " + id
                ));

        CourseResponse response = courseMapper.toResponse(course);

        return response;
    }

    //post
    public CourseResponse addCourse(CourseRequest request) {

        if (courseRepository.existsByCourseName(request.getCourseName())) {
            throw new CourseAlreadyExistsException("course already exits"
                +request.getCourseName()
            );
        }

        Course course = courseRepository.save(courseMapper.toEntity(request));

        CourseResponse response = new CourseResponse(course.getCourseId(), course.getCourseName());

        return response;


    }

    //delete
    public void deleteCourse(int id) {
        Course course = courseRepository.findById(id)
                        .orElseThrow(() -> new CourseNotFoundException(
                            "Course not found" +id
                        ));

        if(studentRepository.existsByCourse_Id(id)) {
            throw new CourseInUseException(
                "cannot delete the course because its in use"
            );
        }

        courseRepository.deleteById(id);

        
    }

    //update
    public CourseResponse updateCourse(UpdateCourseRequest request, int courseId) {

        Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new CourseNotFoundException("course not found with id " +courseId));

        course.setCourseName(request.getCourseName());

        Course updatedCourse = courseRepository.save(course);

        return courseMapper.toResponse(updatedCourse);
    }




}
