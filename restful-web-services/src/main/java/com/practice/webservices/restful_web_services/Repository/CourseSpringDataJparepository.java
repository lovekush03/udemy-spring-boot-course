package com.practice.webservices.restful_web_services.Repository;

import com.practice.webservices.restful_web_services.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseSpringDataJparepository extends JpaRepository<Course,Long> {
    List<Course> findByAuthor(String authorName);
    List<Course> findByName(String courseName);
}
