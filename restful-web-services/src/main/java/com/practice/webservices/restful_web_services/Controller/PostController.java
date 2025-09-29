package com.practice.webservices.restful_web_services.Controller;

import com.practice.webservices.restful_web_services.Entity.Post;
import com.practice.webservices.restful_web_services.Repository.PostRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class PostController {
    private final PostRepository postRepository;

    public PostController(PostRepository postRepository){
        this.postRepository = postRepository;
    }

    @GetMapping("/jpa/posts")
    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }

    @GetMapping("/jpa/posts/{id}")
    public Post retrievePostById(@PathVariable Integer id){
        Optional<Post> requiredPost = postRepository.findById(id);
        if(requiredPost.isEmpty()){
            throw new RuntimeException("Post Not Found with id: "+id);
        }
        return requiredPost.get();
    }
}
