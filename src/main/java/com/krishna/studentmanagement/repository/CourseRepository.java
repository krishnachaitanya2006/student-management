package com.krishna.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.krishna.studentmanagement.model.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    Boolean existsByCourseName(String name);
    //void deleteByCourseId(int id);
    
}
