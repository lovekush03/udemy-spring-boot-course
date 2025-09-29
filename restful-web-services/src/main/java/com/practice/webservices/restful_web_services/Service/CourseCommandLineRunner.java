package com.practice.webservices.restful_web_services.Service;

import com.practice.webservices.restful_web_services.Entity.Course;
import com.practice.webservices.restful_web_services.Repository.CourseJDBCRepository;
import com.practice.webservices.restful_web_services.Repository.CourseJPARepository;
import com.practice.webservices.restful_web_services.Repository.CourseSpringDataJparepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
public class CourseCommandLineRunner implements CommandLineRunner {
//    @Autowired
//    private CourseJDBCRepository repository;

//    @Autowired
//    private CourseJPARepository repository;

    @Autowired
    private CourseSpringDataJparepository repository;
    @Override
    public void run(String... args) throws Exception {
        /*
        repository.insert(new Course(1l,"Learn AWS Now!","Emily"));
        repository.insert(new Course(2l,"Learn Azure Now!","Adam"));
        repository.insert(new Course(3l,"Learn Full Stack Web Development!","Harry"));

        repository.delete(2l);

        System.out.println(repository.getCourseById(1l));
        System.out.println(repository.getCourseById(3l));

         */

        repository.save(new Course(1l,"Learn AWS Now!","Emily"));
        repository.save(new Course(2l,"Learn Azure Now!","Adam"));
        repository.save(new Course(3l,"Learn Full Stack Web Development!","Harry"));

        repository.deleteById(2l);

        System.out.println(repository.findById(1l));
        System.out.println(repository.findById(3l));

        System.out.println(repository.findByAuthor("Emily"));

        System.out.println(repository.findByName("Learn Full Stack Web Development!"));
    }
}
