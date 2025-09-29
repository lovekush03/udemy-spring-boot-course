package com.practice.webservices.restful_web_services.Repository;

import com.practice.webservices.restful_web_services.Entity.Course;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class CourseJPARepository {
    @PersistenceContext       //More Specific Annotation to express dependency on container managed EntityManager
    private EntityManager entityManager;

    public void insert(Course course){
        entityManager.merge(course);
    }
    public Course getCourseById(long id){
        return entityManager.find(Course.class, id);
    }
    public void delete(long id){
        Course course = entityManager.find(Course.class, id);
        entityManager.remove(course);
    }
}
