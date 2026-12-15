package com.krishna.studentmanagement.service;

import org.springframework.stereotype.Service;

//repoistories
import com.krishna.studentmanagement.repository.StudentRepository;
import com.krishna.studentmanagement.repository.CourseRepository;

import com.krishna.studentmanagement.model.Student;
import com.krishna.studentmanagement.model.Course;

import com.krishna.studentmanagement.dto.CreateStudentRequest;
import com.krishna.studentmanagement.dto.StudentResponse;
import com.krishna.studentmanagement.dto.UpdateStudentRequest;

import com.krishna.studentmanagement.exception.CourseNotFoundException;
import com.krishna.studentmanagement.exception.StudentNotFoundException;

import com.krishna.studentmanagement.mapper.StudentMapper;

//pagination
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
//import java.util.HashMap;
import java.util.List;




@Service
public class StudentService
{
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final CourseRepository courseRepository;

    // Beans
    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper, CourseRepository courseRepository)
    {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
        this.courseRepository = courseRepository;
    }


    //add student
    public StudentResponse addStudent(CreateStudentRequest request)
    {

        //checking if the course exits before mapping it into a entity
        Course course = courseRepository.findById(request.getCourseId()).orElseThrow(()-> new CourseNotFoundException("Course not found" + request.getCourseId()));
        
        //mapping request to student (to insert into db)
        Student student = studentMapper.toEntity(request);
        student.setCourse(course);
        

       Student savedStudent = studentRepository.save(student);

        //mapping student into studentresponse(to send back the response after inserting)
       StudentResponse response = studentMapper.toResponse(savedStudent);

       
       return response;
    }

    // return all students
    public Page<Student> getAllStudents(Pageable pageable)
    {
        return studentRepository.findAll(pageable);
    }

    //finding by name
    public List<StudentResponse> findByName(String name)
    {
        List<Student> students = studentRepository.findByName(name);

        List<StudentResponse> responses = new ArrayList<>();

        for(Student item : students)
        {
            StudentResponse response = studentMapper.toResponse(item);

            responses.add(response);
        }

        return responses;
    }

    //find by id
    public Student findById(int id)
    {
        //Optional<Student> optional = studentRepository.findById(id);
        Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("student not found"));

        return student;

    }

    //deleting a student
    public void deleteStudent(int id)
    {
        Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("studnt not found"));

        studentRepository.delete(student);
    }

    //updating a student
    public StudentResponse updateStudent(int id, UpdateStudentRequest updatedStudent)
    {
        Student student = studentRepository.findById(id).orElseThrow(()-> new StudentNotFoundException("student not found"));

        Course course = courseRepository.findById(updatedStudent.getCourseId()).orElseThrow(()-> new CourseNotFoundException("Course not found " + updatedStudent.getCourseId()));

        student.setName(updatedStudent.getName());
        student.setAge(updatedStudent.getAge());
        student.setCourse(course);

        Student savedStudent = studentRepository.save(student);

        StudentResponse response = studentMapper.toResponse(savedStudent);

        return response;
    }

    //find by nameContaining
    public Page<StudentResponse> findByNameContaining(String name, Pageable pageable) {

        Page<Student> students = studentRepository.findByNameContaining(name, pageable);

        
        return students.map(studentMapper::toResponse);

    }

    //find by course
    public List<StudentResponse> findByCourse(Course course) {

        List<Student> students = studentRepository.findByCourse(course);

        List<StudentResponse> response = new ArrayList<>();

        for(Student student : students) {

            response.add(studentMapper.toResponse(student));
        }

        return response;

    }

    public Page<StudentResponse> findByNameContainingAndCourseName(String name, String courseName, Pageable pageable) {

        Page<Student> students = studentRepository.findByNameContainingAndCourse_CourseName(name, courseName, pageable);

        //List<StudentResponse> response = new ArrayList<>();

        return students.map(studentMapper::toResponse);
    }

    //find by age between
    public Page<StudentResponse> findByAgeBetween(int minAge, int maxAge, Pageable page) {
        Page<Student> students = studentRepository.findByAgeBetween(minAge, maxAge, page);

        return students.map(studentMapper::toResponse);
    }


    
}
