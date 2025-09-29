package com.practice.webservices.restful_web_services.Repository;

import com.practice.webservices.restful_web_services.Entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Integer> {
}
