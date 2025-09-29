package com.practice.webservices.restful_web_services.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {
    @Id          //Primary Key
    private Long id;
    @Column(name = "name")            //Creating mapping between entity and table
    private String name;
    @Column(name="author")            // mainly used when name in Bean are different from column names in table
    private String author;

    public Course(){
    }

    public Course(Long id, String name, String author){
        this.id = id;
        this.name = name;
        this.author = author;
    }

    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getAuthor(){
        return author;
    }

    public void setId(Long id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setAuthor(String author){
        this.author = author;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", author='" + author + '\'' +
                '}';
    }
}
