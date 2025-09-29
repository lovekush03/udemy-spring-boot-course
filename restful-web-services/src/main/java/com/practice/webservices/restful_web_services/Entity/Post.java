package com.practice.webservices.restful_web_services.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Post {
    @Id
    @GeneratedValue
    private Integer id;

    private String description;
    @ManyToOne(fetch = FetchType.LAZY)  //Don't want to user to be loaded with posts
    @JsonIgnore
    private User user;

    public Post(){
    }
    public Post(int id, String description){
        this.id = id;
        this.description = description;
    }
    public Integer getId(){
        return id;
    }
    public String getDescription(){
        return description;
    }
    public void setId(){
        this.id = id;
    }
    public void setDescription(){
        this.description = description;
    }
    public User getUser(){
        return user;
    }
    public void setUser(User user){
        this.user = user;
    }
    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", description='" + description + '\'' +
                '}';
    }
}
