package com.krishna.studentmanagement.repository;

//import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

//models
import com.krishna.studentmanagement.model.Student;
import com.krishna.studentmanagement.model.Course;

//pagnation
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
// Pageable = tells Spring Data what to fetch
// Page<User> = contains what was fetched + metadata

public interface StudentRepository extends JpaRepository<Student, Integer>
{
    List<Student> findByName(String name);

    Page<Student> findByNameContaining(String name, Pageable pageable);

    List<Student> findByCourse(Course course);

    Page<Student> findByNameContainingAndCourse_CourseName(String name, String courseName, Pageable page);

    Page<Student> findByAgeBetween(
        int minAge,
        int maxAge,
        Pageable page
    );

    boolean existsByCourse_Id(int courseId);
    
}
