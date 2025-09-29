package com.practice.webservices.restful_web_services.Repository;

import com.practice.webservices.restful_web_services.Entity.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CourseJDBCRepository {
    @Autowired
    private JdbcTemplate springJdbcTemplate;

    private static String INSERT_QUERY = """
                insert into Course (id, name,author) values
                (?, ?, ?);
            """;

    private static String DELETE_QUERY = """
                delete from Course where id = ?
            """;

    private static String SELECT_QUERY = """
                Select * from Course where id = ?
            """;

    public void insert(Course course){
        springJdbcTemplate.update(INSERT_QUERY, course.getId(), course.getName(), course.getAuthor());
    }

    public void delete(Long id){
        springJdbcTemplate.update(DELETE_QUERY,id);
    }

    public Course getCourseById(Long id){
        return springJdbcTemplate.queryForObject(SELECT_QUERY,new BeanPropertyRowMapper<>(Course.class),id);
    }
}
